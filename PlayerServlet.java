package com.sportsleague.servlet;

import com.sportsleague.dao.PlayerDAO;
import com.sportsleague.dao.TeamDAO;
import com.sportsleague.dao.UserDAO;
import com.sportsleague.model.Player;
import com.sportsleague.model.User;
import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Player Servlet
 * Handles player roster management
 * Created by Jeyromy Metho
 */
@WebServlet("/players")
public class PlayerServlet extends HttpServlet {
    private PlayerDAO playerDAO;
    private TeamDAO teamDAO;
    private UserDAO userDAO;
    
    @Override
    public void init() throws ServletException {
        playerDAO = new PlayerDAO();
        teamDAO = new TeamDAO();
        userDAO = new UserDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        String action = request.getParameter("action");
        String teamIdParam = request.getParameter("teamId");
        
        if ("new".equals(action) && teamIdParam != null) {
            // Show add player form
            try {
                int teamId = Integer.parseInt(teamIdParam);
                request.setAttribute("team", teamDAO.getTeamById(teamId));
                request.setAttribute("users", userDAO.getUsersByRole("PLAYER"));
                request.getRequestDispatcher("/playerForm.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendRedirect("teams?error=Invalid team ID");
            }
        } else if (teamIdParam != null) {
            // Show players for a team
            try {
                int teamId = Integer.parseInt(teamIdParam);
                request.setAttribute("team", teamDAO.getTeamById(teamId));
                request.setAttribute("players", playerDAO.getPlayersByTeam(teamId));
                request.getRequestDispatcher("/players.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendRedirect("teams?error=Invalid team ID");
            }
        } else {
            response.sendRedirect("teams");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        // Only team managers and admins can add players
        if (!user.isAdmin() && !user.isTeamManager()) {
            response.sendRedirect("teams?error=Permission denied");
            return;
        }
        
        String userIdParam = request.getParameter("userId");
        String teamIdParam = request.getParameter("teamId");
        String jerseyNumberParam = request.getParameter("jerseyNumber");
        String position = request.getParameter("position");
        
        // Validate input
        if (userIdParam == null || teamIdParam == null || 
            jerseyNumberParam == null || jerseyNumberParam.trim().isEmpty()) {
            response.sendRedirect("teams?error=All fields are required");
            return;
        }
        
        try {
            int userId = Integer.parseInt(userIdParam);
            int teamId = Integer.parseInt(teamIdParam);
            int jerseyNumber = Integer.parseInt(jerseyNumberParam);
            
            Player player = new Player();
            player.setUserId(userId);
            player.setTeamId(teamId);
            player.setJerseyNumber(jerseyNumber);
            player.setPosition(position != null ? position.trim() : "");
            player.setDateJoined(LocalDate.now().toString());
            
            if (playerDAO.addPlayer(player)) {
                response.sendRedirect("players?teamId=" + teamId + "&success=Player added successfully");
            } else {
                response.sendRedirect("players?teamId=" + teamId + "&error=Failed to add player. Player may already be on this team.");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("teams?error=Invalid input");
        }
    }
}

