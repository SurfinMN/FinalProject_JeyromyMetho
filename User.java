package com.sportsleague.model;

/**
 * User model class representing a user in the system
 * Supports multiple roles: ADMIN, TEAM_MANAGER, PLAYER, PUBLIC
 * Created by Jeyromy Metho
 */
public class User {
    private int userId;
    private String username;
    private String password;
    private String email;
    private String role;
    private String firstName;
    private String lastName;
    private boolean isActive;
    
    // Default constructor
    public User() {
    }
    
    // Constructor with parameters
    public User(int userId, String username, String password, String email, 
                String role, String firstName, String lastName, boolean isActive) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.firstName = firstName;
        this.lastName = lastName;
        this.isActive = isActive;
    }
    
    // Getters and Setters
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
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
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    // Check if user has admin role
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
    
    // Check if user is team manager
    public boolean isTeamManager() {
        return "TEAM_MANAGER".equals(role);
    }
    
    // Check if user is player
    public boolean isPlayer() {
        return "PLAYER".equals(role);
    }
}

