package com.sportsleague.dao;

import com.sportsleague.model.Game;
import com.sportsleague.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Game operations
 * Handles all database operations related to games
 * Created by Jeyromy Metho
 */
public class GameDAO {
    
    /**
     * Get all games in a league
     * @param leagueId League ID
     * @return List of games
     */
    public List<Game> getGamesByLeague(int leagueId) {
        String sql = "SELECT g.*, ht.team_name as home_team_name, at.team_name as away_team_name " +
                     "FROM games g " +
                     "JOIN teams ht ON g.home_team_id = ht.team_id " +
                     "JOIN teams at ON g.away_team_id = at.team_id " +
                     "WHERE g.league_id = ? " +
                     "ORDER BY g.game_date DESC";
        List<Game> games = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, leagueId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                games.add(mapResultSetToGame(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting games by league: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return games;
    }
    
    /**
     * Get upcoming games for a league
     * @param leagueId League ID
     * @return List of upcoming games
     */
    public List<Game> getUpcomingGames(int leagueId) {
        String sql = "SELECT g.*, ht.team_name as home_team_name, at.team_name as away_team_name " +
                     "FROM games g " +
                     "JOIN teams ht ON g.home_team_id = ht.team_id " +
                     "JOIN teams at ON g.away_team_id = at.team_id " +
                     "WHERE g.league_id = ? AND g.status = 'SCHEDULED' AND g.game_date >= NOW() " +
                     "ORDER BY g.game_date ASC";
        List<Game> games = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, leagueId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                games.add(mapResultSetToGame(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting upcoming games: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return games;
    }
    
    /**
     * Get games for a specific team
     * @param teamId Team ID
     * @return List of games
     */
    public List<Game> getGamesByTeam(int teamId) {
        String sql = "SELECT g.*, ht.team_name as home_team_name, at.team_name as away_team_name " +
                     "FROM games g " +
                     "JOIN teams ht ON g.home_team_id = ht.team_id " +
                     "JOIN teams at ON g.away_team_id = at.team_id " +
                     "WHERE (g.home_team_id = ? OR g.away_team_id = ?) " +
                     "ORDER BY g.game_date DESC";
        List<Game> games = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, teamId);
            pstmt.setInt(2, teamId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                games.add(mapResultSetToGame(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting games by team: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return games;
    }
    
    /**
     * Get game by ID
     * @param gameId Game ID
     * @return Game object
     */
    public Game getGameById(int gameId) {
        String sql = "SELECT g.*, ht.team_name as home_team_name, at.team_name as away_team_name " +
                     "FROM games g " +
                     "JOIN teams ht ON g.home_team_id = ht.team_id " +
                     "JOIN teams at ON g.away_team_id = at.team_id " +
                     "WHERE g.game_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, gameId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToGame(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting game by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }
    
    /**
     * Create a new game
     * @param game Game object to create
     * @return true if successful, false otherwise
     */
    public boolean createGame(Game game) {
        String sql = "INSERT INTO games (league_id, home_team_id, away_team_id, game_date, location, status) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, game.getLeagueId());
            pstmt.setInt(2, game.getHomeTeamId());
            pstmt.setInt(3, game.getAwayTeamId());
            pstmt.setString(4, game.getGameDate());
            pstmt.setString(5, game.getLocation());
            pstmt.setString(6, game.getStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating game: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Update game scores
     * @param gameId Game ID
     * @param homeScore Home team score
     * @param awayScore Away team score
     * @return true if successful
     */
    public boolean updateGameScores(int gameId, int homeScore, int awayScore) {
        String sql = "UPDATE games SET home_score = ?, away_score = ?, status = 'COMPLETED' WHERE game_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, homeScore);
            pstmt.setInt(2, awayScore);
            pstmt.setInt(3, gameId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating game scores: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Map ResultSet to Game object
     */
    private Game mapResultSetToGame(ResultSet rs) throws SQLException {
        Game game = new Game();
        game.setGameId(rs.getInt("game_id"));
        game.setLeagueId(rs.getInt("league_id"));
        game.setHomeTeamId(rs.getInt("home_team_id"));
        game.setAwayTeamId(rs.getInt("away_team_id"));
        game.setGameDate(rs.getString("game_date"));
        game.setLocation(rs.getString("location"));
        
        int homeScore = rs.getInt("home_score");
        int awayScore = rs.getInt("away_score");
        if (!rs.wasNull()) {
            game.setHomeScore(homeScore);
            game.setAwayScore(awayScore);
        }
        
        game.setStatus(rs.getString("status"));
        game.setHomeTeamName(rs.getString("home_team_name"));
        game.setAwayTeamName(rs.getString("away_team_name"));
        return game;
    }
    
    /**
     * Close database resources
     */
    private void closeResources(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) DBConnection.closeConnection(conn);
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}

