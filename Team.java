package com.sportsleague.model;

/**
 * Team model class representing a team in a league
 * Created by Jeyromy Metho
 */
public class Team {
    private int teamId;
    private String teamName;
    private int leagueId;
    private int managerId;
    private int wins;
    private int losses;
    private int ties;
    private int pointsFor;
    private int pointsAgainst;
    
    // Default constructor
    public Team() {
    }
    
    // Constructor with parameters
    public Team(int teamId, String teamName, int leagueId, int managerId, 
                int wins, int losses, int ties, int pointsFor, int pointsAgainst) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.leagueId = leagueId;
        this.managerId = managerId;
        this.wins = wins;
        this.losses = losses;
        this.ties = ties;
        this.pointsFor = pointsFor;
        this.pointsAgainst = pointsAgainst;
    }
    
    // Getters and Setters
    public int getTeamId() {
        return teamId;
    }
    
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    
    public String getTeamName() {
        return teamName;
    }
    
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    
    public int getLeagueId() {
        return leagueId;
    }
    
    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }
    
    public int getManagerId() {
        return managerId;
    }
    
    public void setManagerId(int managerId) {
        this.managerId = managerId;
    }
    
    public int getWins() {
        return wins;
    }
    
    public void setWins(int wins) {
        this.wins = wins;
    }
    
    public int getLosses() {
        return losses;
    }
    
    public void setLosses(int losses) {
        this.losses = losses;
    }
    
    public int getTies() {
        return ties;
    }
    
    public void setTies(int ties) {
        this.ties = ties;
    }
    
    public int getPointsFor() {
        return pointsFor;
    }
    
    public void setPointsFor(int pointsFor) {
        this.pointsFor = pointsFor;
    }
    
    public int getPointsAgainst() {
        return pointsAgainst;
    }
    
    public void setPointsAgainst(int pointsAgainst) {
        this.pointsAgainst = pointsAgainst;
    }
    
    // Calculate win percentage
    public double getWinPercentage() {
        int totalGames = wins + losses + ties;
        if (totalGames == 0) {
            return 0.0;
        }
        return (double) wins / totalGames;
    }
    
    // Calculate total games played
    public int getTotalGames() {
        return wins + losses + ties;
    }
    
    // Calculate point differential
    public int getPointDifferential() {
        return pointsFor - pointsAgainst;
    }
}

