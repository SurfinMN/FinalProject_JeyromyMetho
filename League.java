package com.sportsleague.model;

/**
 * League model class representing a sports league
 * Created by Jeyromy Metho
 */
public class League {
    private int leagueId;
    private String leagueName;
    private String sportType;
    private String season;
    private int year;
    private int adminId;
    
    // Default constructor
    public League() {
    }
    
    // Constructor with parameters
    public League(int leagueId, String leagueName, String sportType, 
                  String season, int year, int adminId) {
        this.leagueId = leagueId;
        this.leagueName = leagueName;
        this.sportType = sportType;
        this.season = season;
        this.year = year;
        this.adminId = adminId;
    }
    
    // Getters and Setters
    public int getLeagueId() {
        return leagueId;
    }
    
    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }
    
    public String getLeagueName() {
        return leagueName;
    }
    
    public void setLeagueName(String leagueName) {
        this.leagueName = leagueName;
    }
    
    public String getSportType() {
        return sportType;
    }
    
    public void setSportType(String sportType) {
        this.sportType = sportType;
    }
    
    public String getSeason() {
        return season;
    }
    
    public void setSeason(String season) {
        this.season = season;
    }
    
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    public int getAdminId() {
        return adminId;
    }
    
    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }
    
    public String getFullName() {
        return leagueName + " - " + season + " " + year;
    }
}

