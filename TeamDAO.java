package com.sportsleague.dao;

import com.sportsleague.model.Team;
import com.sportsleague.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Team operations
 * Handles all database operations related to teams
 * Created by Jeyromy Metho
 */
public class TeamDAO {
    
    /**
     * Get all teams in a league
     * @param leagueId League ID
     * @return List of teams
     */
    public List<Team> getTeamsByLeague(int leagueId) {
        String sql = "SELECT * FROM teams WHERE league_id = ? ORDER BY wins DESC, points_for DESC";
        List<Team> teams = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, leagueId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                teams.add(mapResultSetToTeam(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting teams by league: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return teams;
    }
    
    /**
     * Get team by ID
     * @param teamId Team ID
     * @return Team object
     */
    public Team getTeamById(int teamId) {
        String sql = "SELECT * FROM teams WHERE team_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, teamId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToTeam(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting team by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }
    
    /**
     * Get teams managed by a user
     * @param managerId Manager user ID
     * @return List of teams
     */
    public List<Team> getTeamsByManager(int managerId) {
        String sql = "SELECT * FROM teams WHERE manager_id = ?";
        List<Team> teams = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, managerId);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                teams.add(mapResultSetToTeam(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting teams by manager: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return teams;
    }
    
    /**
     * Create a new team
     * @param team Team object to create
     * @return true if successful, false otherwise
     */
    public boolean createTeam(Team team) {
        String sql = "INSERT INTO teams (team_name, league_id, manager_id) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, team.getTeamName());
            pstmt.setInt(2, team.getLeagueId());
            pstmt.setInt(3, team.getManagerId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating team: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Update team statistics
     * @param teamId Team ID
     * @param wins Wins
     * @param losses Losses
     * @param ties Ties
     * @param pointsFor Points for
     * @param pointsAgainst Points against
     * @return true if successful
     */
    public boolean updateTeamStats(int teamId, int wins, int losses, int ties, 
                                    int pointsFor, int pointsAgainst) {
        String sql = "UPDATE teams SET wins = ?, losses = ?, ties = ?, points_for = ?, points_against = ? WHERE team_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, wins);
            pstmt.setInt(2, losses);
            pstmt.setInt(3, ties);
            pstmt.setInt(4, pointsFor);
            pstmt.setInt(5, pointsAgainst);
            pstmt.setInt(6, teamId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating team stats: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Map ResultSet to Team object
     */
    private Team mapResultSetToTeam(ResultSet rs) throws SQLException {
        Team team = new Team();
        team.setTeamId(rs.getInt("team_id"));
        team.setTeamName(rs.getString("team_name"));
        team.setLeagueId(rs.getInt("league_id"));
        team.setManagerId(rs.getInt("manager_id"));
        team.setWins(rs.getInt("wins"));
        team.setLosses(rs.getInt("losses"));
        team.setTies(rs.getInt("ties"));
        team.setPointsFor(rs.getInt("points_for"));
        team.setPointsAgainst(rs.getInt("points_against"));
        return team;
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

