package com.sportsleague.dao;

import com.sportsleague.model.League;
import com.sportsleague.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for League operations
 * Handles all database operations related to leagues
 * Created by Jeyromy Metho
 */
public class LeagueDAO {
    
    /**
     * Get all leagues
     * @return List of leagues
     */
    public List<League> getAllLeagues() {
        String sql = "SELECT * FROM leagues ORDER BY year DESC, season";
        List<League> leagues = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                leagues.add(mapResultSetToLeague(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all leagues: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return leagues;
    }
    
    /**
     * Get league by ID
     * @param leagueId League ID
     * @return League object
     */
    public League getLeagueById(int leagueId) {
        String sql = "SELECT * FROM leagues WHERE league_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, leagueId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToLeague(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting league by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }
    
    /**
     * Create a new league
     * @param league League object to create
     * @return true if successful, false otherwise
     */
    public boolean createLeague(League league) {
        String sql = "INSERT INTO leagues (league_name, sport_type, season, year, admin_id) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, league.getLeagueName());
            pstmt.setString(2, league.getSportType());
            pstmt.setString(3, league.getSeason());
            pstmt.setInt(4, league.getYear());
            pstmt.setInt(5, league.getAdminId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating league: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Map ResultSet to League object
     */
    private League mapResultSetToLeague(ResultSet rs) throws SQLException {
        League league = new League();
        league.setLeagueId(rs.getInt("league_id"));
        league.setLeagueName(rs.getString("league_name"));
        league.setSportType(rs.getString("sport_type"));
        league.setSeason(rs.getString("season"));
        league.setYear(rs.getInt("year"));
        league.setAdminId(rs.getInt("admin_id"));
        return league;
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

