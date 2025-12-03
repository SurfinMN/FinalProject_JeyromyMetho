package com.sportsleague.model;

/**
 * Player model class representing a player on a team
 * Created by Jeyromy Metho
 */
public class Player {
    private int playerId;
    private int userId;
    private int teamId;
    private int jerseyNumber;
    private String position;
    private String dateJoined;
    private boolean isActive;
    private String firstName;
    private String lastName;
    private String username;
    
    // Default constructor
    public Player() {
    }
    
    // Constructor with parameters
    public Player(int playerId, int userId, int teamId, int jerseyNumber, 
                  String position, String dateJoined, boolean isActive) {
        this.playerId = playerId;
        this.userId = userId;
        this.teamId = teamId;
        this.jerseyNumber = jerseyNumber;
        this.position = position;
        this.dateJoined = dateJoined;
        this.isActive = isActive;
    }
    
    // Getters and Setters
    public int getPlayerId() {
        return playerId;
    }
    
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public int getTeamId() {
        return teamId;
    }
    
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    
    public int getJerseyNumber() {
        return jerseyNumber;
    }
    
    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    public String getDateJoined() {
        return dateJoined;
    }
    
    public void setDateJoined(String dateJoined) {
        this.dateJoined = dateJoined;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getFullName() {
        if (firstName != null && lastName != null) {
            return firstName + " " + lastName;
        }
        return username != null ? username : "Unknown";
    }
}

