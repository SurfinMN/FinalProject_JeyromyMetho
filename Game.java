package com.sportsleague.model;

/**
 * Game model class representing a scheduled or completed game
 * Created by Jeyromy Metho
 */
public class Game {
    private int gameId;
    private int leagueId;
    private int homeTeamId;
    private int awayTeamId;
    private String gameDate;
    private String location;
    private Integer homeScore;
    private Integer awayScore;
    private String status;
    private String homeTeamName;
    private String awayTeamName;
    
    // Default constructor
    public Game() {
    }
    
    // Constructor with parameters
    public Game(int gameId, int leagueId, int homeTeamId, int awayTeamId, 
                String gameDate, String location, Integer homeScore, 
                Integer awayScore, String status) {
        this.gameId = gameId;
        this.leagueId = leagueId;
        this.homeTeamId = homeTeamId;
        this.awayTeamId = awayTeamId;
        this.gameDate = gameDate;
        this.location = location;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.status = status;
    }
    
    // Getters and Setters
    public int getGameId() {
        return gameId;
    }
    
    public void setGameId(int gameId) {
        this.gameId = gameId;
    }
    
    public int getLeagueId() {
        return leagueId;
    }
    
    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }
    
    public int getHomeTeamId() {
        return homeTeamId;
    }
    
    public void setHomeTeamId(int homeTeamId) {
        this.homeTeamId = homeTeamId;
    }
    
    public int getAwayTeamId() {
        return awayTeamId;
    }
    
    public void setAwayTeamId(int awayTeamId) {
        this.awayTeamId = awayTeamId;
    }
    
    public String getGameDate() {
        return gameDate;
    }
    
    public void setGameDate(String gameDate) {
        this.gameDate = gameDate;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Integer getHomeScore() {
        return homeScore;
    }
    
    public void setHomeScore(Integer homeScore) {
        this.homeScore = homeScore;
    }
    
    public Integer getAwayScore() {
        return awayScore;
    }
    
    public void setAwayScore(Integer awayScore) {
        this.awayScore = awayScore;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getHomeTeamName() {
        return homeTeamName;
    }
    
    public void setHomeTeamName(String homeTeamName) {
        this.homeTeamName = homeTeamName;
    }
    
    public String getAwayTeamName() {
        return awayTeamName;
    }
    
    public void setAwayTeamName(String awayTeamName) {
        this.awayTeamName = awayTeamName;
    }
    
    // Check if game is completed
    public boolean isCompleted() {
        return "COMPLETED".equals(status) && homeScore != null && awayScore != null;
    }
    
    // Get winner team ID (returns 0 for tie, -1 if not completed)
    public int getWinnerId() {
        if (!isCompleted()) {
            return -1;
        }
        if (homeScore > awayScore) {
            return homeTeamId;
        } else if (awayScore > homeScore) {
            return awayTeamId;
        }
        return 0; // Tie
    }
}

