package com.sportsleague.servlet;

import com.sportsleague.dao.TeamDAO;
import com.sportsleague.dao.LeagueDAO;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Standings Servlet
 * Displays league standings (public access allowed)
 * Created by Jeyromy Metho
 */
@WebServlet("/standings")
public class StandingsServlet extends HttpServlet {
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
        String leagueIdParam = request.getParameter("leagueId");
        
        if (leagueIdParam != null) {
            try {
                int leagueId = Integer.parseInt(leagueIdParam);
                var league = leagueDAO.getLeagueById(leagueId);
                var teams = teamDAO.getTeamsByLeague(leagueId);
                
                // Sort teams by wins, then by point differential
                teams = teams.stream()
                    .sorted((t1, t2) -> {
                        int winDiff = t2.getWins() - t1.getWins();
                        if (winDiff != 0) return winDiff;
                        return t2.getPointDifferential() - t1.getPointDifferential();
                    })
                    .collect(Collectors.toList());
                
                request.setAttribute("league", league);
                request.setAttribute("teams", teams);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid league ID");
            }
        }
        
        request.setAttribute("leagues", leagueDAO.getAllLeagues());
        request.getRequestDispatcher("/standings.jsp").forward(request, response);
    }
}

