package com.sportsleague.servlet;

import com.sportsleague.dao.TeamDAO;
import com.sportsleague.dao.LeagueDAO;
import com.sportsleague.model.Team;
import com.sportsleague.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Team Servlet
 * Handles team registration and management
 * Created by Jeyromy Metho
 */
@WebServlet("/teams")
public class TeamServlet extends HttpServlet {
    private TeamDAO teamDAO;
    private LeagueDAO leagueDAO;
    
    @Override
    public void init() throws ServletException {
        teamDAO = new TeamDAO();
        leagueDAO = new LeagueDAO();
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
        
        if ("new".equals(action)) {
            // Show team registration form
            request.setAttribute("leagues", leagueDAO.getAllLeagues());
            request.getRequestDispatcher("/teamForm.jsp").forward(request, response);
        } else {
            // List teams
            if (user.isAdmin()) {
                // Admin sees all teams
                String leagueIdParam = request.getParameter("leagueId");
                if (leagueIdParam != null) {
                    int leagueId = Integer.parseInt(leagueIdParam);
                    request.setAttribute("teams", teamDAO.getTeamsByLeague(leagueId));
                    request.setAttribute("league", leagueDAO.getLeagueById(leagueId));
                }
            } else if (user.isTeamManager()) {
                // I see my teams as manager
                request.setAttribute("teams", teamDAO.getTeamsByManager(user.getUserId()));
            }
            request.setAttribute("leagues", leagueDAO.getAllLeagues());
            request.getRequestDispatcher("/teams.jsp").forward(request, response);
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
        
        // Only admins and team managers can create teams
        if (!user.isAdmin() && !user.isTeamManager()) {
            request.setAttribute("error", "You do not have permission to create teams");
            request.getRequestDispatcher("/teams.jsp").forward(request, response);
            return;
        }
        
        String teamName = request.getParameter("teamName");
        String leagueIdParam = request.getParameter("leagueId");
        
        // Validate input
        if (teamName == null || teamName.trim().isEmpty() || 
            leagueIdParam == null || leagueIdParam.trim().isEmpty()) {
            request.setAttribute("error", "Team name and league are required");
            request.setAttribute("leagues", leagueDAO.getAllLeagues());
            request.getRequestDispatcher("/teamForm.jsp").forward(request, response);
            return;
        }
        
        try {
            int leagueId = Integer.parseInt(leagueIdParam);
            Team team = new Team();
            team.setTeamName(teamName.trim());
            team.setLeagueId(leagueId);
            team.setManagerId(user.getUserId());
            
            if (teamDAO.createTeam(team)) {
                response.sendRedirect("teams?success=Team registered successfully");
            } else {
                request.setAttribute("error", "Failed to register team. Team name may already exist in this league.");
                request.setAttribute("leagues", leagueDAO.getAllLeagues());
                request.getRequestDispatcher("/teamForm.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid league ID");
            request.setAttribute("leagues", leagueDAO.getAllLeagues());
            request.getRequestDispatcher("/teamForm.jsp").forward(request, response);
        }
    }
}

