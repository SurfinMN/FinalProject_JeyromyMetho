package com.sportsleague.dao;

import com.sportsleague.model.Player;
import com.sportsleague.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Player operations
 * Handles all database operations related to players
 * Created by Jeyromy Metho
 */
public class PlayerDAO {
    
    /**
     * Get all players on a team
     * @param teamId Team ID
     * @return List of players
     */
    public List<Player> getPlayersByTeam(int teamId) {
        String sql = "SELECT p.*, u.first_name, u.last_name, u.username " +
                     "FROM players p " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "WHERE p.team_id = ? AND p.is_active = TRUE " +
                     "ORDER BY p.jersey_number";
        List<Player> players = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, teamId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                players.add(mapResultSetToPlayer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting players by team: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return players;
    }
    
    /**
     * Get player by ID
     * @param playerId Player ID
     * @return Player object
     */
    public Player getPlayerById(int playerId) {
        String sql = "SELECT p.*, u.first_name, u.last_name, u.username " +
                     "FROM players p " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "WHERE p.player_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, playerId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPlayer(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting player by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }
    
    /**
     * Get player by user ID and team ID
     * @param userId User ID
     * @param teamId Team ID
     * @return Player object
     */
    public Player getPlayerByUserAndTeam(int userId, int teamId) {
        String sql = "SELECT p.*, u.first_name, u.last_name, u.username " +
                     "FROM players p " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "WHERE p.user_id = ? AND p.team_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.setInt(2, teamId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToPlayer(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting player by user and team: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }
    
    /**
     * Add a player to a team
     * @param player Player object to add
     * @return true if successful, false otherwise
     */
    public boolean addPlayer(Player player) {
        String sql = "INSERT INTO players (user_id, team_id, jersey_number, position, date_joined) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, player.getUserId());
            pstmt.setInt(2, player.getTeamId());
            pstmt.setInt(3, player.getJerseyNumber());
            pstmt.setString(4, player.getPosition());
            pstmt.setString(5, player.getDateJoined());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding player: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Remove a player from a team
     * @param playerId Player ID
     * @return true if successful
     */
    public boolean removePlayer(int playerId) {
        String sql = "UPDATE players SET is_active = FALSE WHERE player_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, playerId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error removing player: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Map ResultSet to Player object
     */
    private Player mapResultSetToPlayer(ResultSet rs) throws SQLException {
        Player player = new Player();
        player.setPlayerId(rs.getInt("player_id"));
        player.setUserId(rs.getInt("user_id"));
        player.setTeamId(rs.getInt("team_id"));
        player.setJerseyNumber(rs.getInt("jersey_number"));
        player.setPosition(rs.getString("position"));
        player.setDateJoined(rs.getString("date_joined"));
        player.setActive(rs.getBoolean("is_active"));
        player.setFirstName(rs.getString("first_name"));
        player.setLastName(rs.getString("last_name"));
        player.setUsername(rs.getString("username"));
        return player;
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

