package com.sportsleague.servlet;

import com.sportsleague.dao.LeagueDAO;
import com.sportsleague.dao.TeamDAO;
import com.sportsleague.dao.GameDAO;
import com.sportsleague.model.User;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Dashboard Servlet
 * Displays the main dashboard based on user role
 * Created by Jeyromy Metho
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private LeagueDAO leagueDAO;
    private TeamDAO teamDAO;
    private GameDAO gameDAO;
    
    @Override
    public void init() throws ServletException {
        leagueDAO = new LeagueDAO();
        teamDAO = new TeamDAO();
        gameDAO = new GameDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        String role = user.getRole();
        
        // Get default league (for demo purposes, using first league)
        List<com.sportsleague.model.League> leagues = leagueDAO.getAllLeagues();
        if (!leagues.isEmpty()) {
            int leagueId = leagues.get(0).getLeagueId();
            request.setAttribute("league", leagues.get(0));
            
            // Get data based on role
            if ("ADMIN".equals(role)) {
                // Admin sees all teams and games
                request.setAttribute("teams", teamDAO.getTeamsByLeague(leagueId));
                request.setAttribute("games", gameDAO.getGamesByLeague(leagueId));
            } else if ("TEAM_MANAGER".equals(role)) {
                // I see my teams as manager
                request.setAttribute("teams", teamDAO.getTeamsByManager(user.getUserId()));
                request.setAttribute("upcomingGames", gameDAO.getUpcomingGames(leagueId));
            } else if ("PLAYER".equals(role)) {
                // I see my team info as player
                request.setAttribute("upcomingGames", gameDAO.getUpcomingGames(leagueId));
            }
            
            // I can see upcoming games when logged in
            request.setAttribute("upcomingGames", gameDAO.getUpcomingGames(leagueId));
        }
        
        request.setAttribute("leagues", leagues);
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}

