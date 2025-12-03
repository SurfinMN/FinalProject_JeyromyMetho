package com.sportsleague.servlet;

import com.sportsleague.dao.GameDAO;
import com.sportsleague.dao.TeamDAO;
import com.sportsleague.dao.LeagueDAO;
import com.sportsleague.model.Game;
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
 * Game Servlet
 * Handles game scheduling and score entry
 * Created by Jeyromy Metho
 */
@WebServlet("/games")
public class GameServlet extends HttpServlet {
    private GameDAO gameDAO;
    private TeamDAO teamDAO;
    private LeagueDAO leagueDAO;
    
    @Override
    public void init() throws ServletException {
        gameDAO = new GameDAO();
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
        
        String action = request.getParameter("action");
        String leagueIdParam = request.getParameter("leagueId");
        
        if ("new".equals(action)) {
            // Show game creation form
            if (leagueIdParam != null) {
                try {
                    int leagueId = Integer.parseInt(leagueIdParam);
                    request.setAttribute("league", leagueDAO.getLeagueById(leagueId));
                    request.setAttribute("teams", teamDAO.getTeamsByLeague(leagueId));
                    request.getRequestDispatcher("/gameForm.jsp").forward(request, response);
                } catch (NumberFormatException e) {
                    response.sendRedirect("dashboard?error=Invalid league ID");
                }
            } else {
                request.setAttribute("leagues", leagueDAO.getAllLeagues());
                request.getRequestDispatcher("/gameForm.jsp").forward(request, response);
            }
        } else if (leagueIdParam != null) {
            // Show games for a league
            try {
                int leagueId = Integer.parseInt(leagueIdParam);
                request.setAttribute("league", leagueDAO.getLeagueById(leagueId));
                request.setAttribute("games", gameDAO.getGamesByLeague(leagueId));
                request.setAttribute("upcomingGames", gameDAO.getUpcomingGames(leagueId));
                request.getRequestDispatcher("/games.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendRedirect("dashboard?error=Invalid league ID");
            }
        } else {
            // Show all games (default to first league)
            var leagues = leagueDAO.getAllLeagues();
            if (!leagues.isEmpty()) {
                int leagueId = leagues.get(0).getLeagueId();
                request.setAttribute("league", leagues.get(0));
                request.setAttribute("games", gameDAO.getGamesByLeague(leagueId));
                request.setAttribute("upcomingGames", gameDAO.getUpcomingGames(leagueId));
            }
            request.setAttribute("leagues", leagues);
            request.getRequestDispatcher("/games.jsp").forward(request, response);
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
        String action = request.getParameter("action");
        
        if ("create".equals(action)) {
            // Create new game (Admin only)
            if (!user.isAdmin()) {
                response.sendRedirect("games?error=Only administrators can create games");
                return;
            }
            
            String leagueIdParam = request.getParameter("leagueId");
            String homeTeamIdParam = request.getParameter("homeTeamId");
            String awayTeamIdParam = request.getParameter("awayTeamId");
            String gameDate = request.getParameter("gameDate");
            String location = request.getParameter("location");
            
            // Validate input
            if (leagueIdParam == null || homeTeamIdParam == null || 
                awayTeamIdParam == null || gameDate == null || gameDate.trim().isEmpty()) {
                response.sendRedirect("games?action=new&error=All required fields must be filled");
                return;
            }
            
            try {
                int leagueId = Integer.parseInt(leagueIdParam);
                int homeTeamId = Integer.parseInt(homeTeamIdParam);
                int awayTeamId = Integer.parseInt(awayTeamIdParam);
                
                if (homeTeamId == awayTeamId) {
                    response.sendRedirect("games?action=new&error=Home and away teams must be different");
                    return;
                }
                
                Game game = new Game();
                game.setLeagueId(leagueId);
                game.setHomeTeamId(homeTeamId);
                game.setAwayTeamId(awayTeamId);
                game.setGameDate(gameDate);
                game.setLocation(location != null ? location.trim() : "");
                game.setStatus("SCHEDULED");
                
                if (gameDAO.createGame(game)) {
                    response.sendRedirect("games?leagueId=" + leagueId + "&success=Game scheduled successfully");
                } else {
                    response.sendRedirect("games?action=new&error=Failed to schedule game");
                }
            } catch (NumberFormatException e) {
                response.sendRedirect("games?action=new&error=Invalid input");
            }
        } else if ("updateScore".equals(action)) {
            // Update game scores (Admin and Team Manager)
            if (!user.isAdmin() && !user.isTeamManager()) {
                response.sendRedirect("games?error=Permission denied");
                return;
            }
            
            String gameIdParam = request.getParameter("gameId");
            String homeScoreParam = request.getParameter("homeScore");
            String awayScoreParam = request.getParameter("awayScore");
            
            if (gameIdParam == null || homeScoreParam == null || awayScoreParam == null) {
                response.sendRedirect("games?error=All score fields are required");
                return;
            }
            
            try {
                int gameId = Integer.parseInt(gameIdParam);
                int homeScore = Integer.parseInt(homeScoreParam);
                int awayScore = Integer.parseInt(awayScoreParam);
                
                if (gameDAO.updateGameScores(gameId, homeScore, awayScore)) {
                    // Update team statistics
                    updateTeamStats(gameId);
                    Game game = gameDAO.getGameById(gameId);
                    response.sendRedirect("games?leagueId=" + game.getLeagueId() + "&success=Scores updated successfully");
                } else {
                    response.sendRedirect("games?error=Failed to update scores");
                }
            } catch (NumberFormatException e) {
                response.sendRedirect("games?error=Invalid score input");
            }
        }
    }
    
    /**
     * Update team statistics after a game is completed
     */
    private void updateTeamStats(int gameId) {
        Game game = gameDAO.getGameById(gameId);
        if (game == null || !game.isCompleted()) {
            return;
        }
        
        TeamDAO teamDAO = new TeamDAO();
        var homeTeam = teamDAO.getTeamById(game.getHomeTeamId());
        var awayTeam = teamDAO.getTeamById(game.getAwayTeamId());
        
        if (homeTeam == null || awayTeam == null) {
            return;
        }
        
        // Update home team
        int homeWins = homeTeam.getWins();
        int homeLosses = homeTeam.getLosses();
        int homeTies = homeTeam.getTies();
        int homePointsFor = homeTeam.getPointsFor() + game.getHomeScore();
        int homePointsAgainst = homeTeam.getPointsAgainst() + game.getAwayScore();
        
        // Update away team
        int awayWins = awayTeam.getWins();
        int awayLosses = awayTeam.getLosses();
        int awayTies = awayTeam.getTies();
        int awayPointsFor = awayTeam.getPointsFor() + game.getAwayScore();
        int awayPointsAgainst = awayTeam.getPointsAgainst() + game.getHomeScore();
        
        // Determine winner
        if (game.getHomeScore() > game.getAwayScore()) {
            homeWins++;
            awayLosses++;
        } else if (game.getAwayScore() > game.getHomeScore()) {
            awayWins++;
            homeLosses++;
        } else {
            homeTies++;
            awayTies++;
        }
        
        // Update database
        teamDAO.updateTeamStats(game.getHomeTeamId(), homeWins, homeLosses, homeTies, 
                                homePointsFor, homePointsAgainst);
        teamDAO.updateTeamStats(game.getAwayTeamId(), awayWins, awayLosses, awayTies, 
                                awayPointsFor, awayPointsAgainst);
    }
}

