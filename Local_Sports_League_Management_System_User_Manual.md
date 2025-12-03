# Local Sports League Management System
## User Manual

**Author**: Jeyromy Metho

### Table of Contents
1. [Introduction](#introduction)
2. [Getting Started](#getting-started)
3. [User Roles](#user-roles)
4. [Step-by-Step Guides](#step-by-step-guides)
   - [Registration and Login](#registration-and-login)
   - [League Administrator Functions](#league-administrator-functions)
   - [Team Manager Functions](#team-manager-functions)
   - [Player Functions](#player-functions)
   - [Public Viewer Functions](#public-viewer-functions)
5. [Common Tasks](#common-tasks)
6. [Tips and Troubleshooting](#tips-and-troubleshooting)

---

## Introduction

I created the Local Sports League Management System as a web-based application designed to help manage local sports leagues. My system allows users to manage teams, players, game schedules, and view league standings. The system is accessible from any device with a web browser.

---

## Getting Started

### Accessing the System

1. Open your web browser (Chrome, Firefox, Safari, or Edge)
2. Navigate to the application URL (provided by your system administrator)
3. You will see the home page with options to Login or Register

### System Requirements

- Modern web browser (Chrome, Firefox, Safari, or Edge)
- Internet connection
- JavaScript enabled

---

## User Roles

The system supports four user roles with different levels of access:

1. **League Administrator (ADMIN)**: Full access to all system features
2. **Team Manager (TEAM_MANAGER)**: Can manage teams and rosters
3. **Player (PLAYER)**: Can view team information and schedules
4. **Public Viewer (PUBLIC)**: Can view public standings and schedules

---

## Step-by-Step Guides

### Registration and Login

#### Registering a New Account

1. **Navigate to Registration Page**
   - From the home page, click the "Register" button in the navigation bar
   - Or click "Register" from the home page hero section

2. **Fill Out Registration Form**
   - Enter your **First Name**
   - Enter your **Last Name**
   - Choose a unique **Username** (this will be used for login)
   - Enter your **Email** address
   - Create a **Password**
   - Select your **Role** from the dropdown:
     - Public Viewer: View-only access
     - Player: Can view team information
     - Team Manager: Can manage teams and rosters
   - **Note**: Admin role must be assigned by system administrator

3. **Submit Registration**
   - Click the "Register" button
   - If successful, you will be redirected to the login page
   - If there's an error (e.g., username already exists), you'll see an error message

4. **Login to Your Account**
   - Enter your **Username**
   - Enter your **Password**
   - Click "Login"
   - You will be redirected to your dashboard based on your role

**Common Error**: "Username already exists"
- **Solution**: Choose a different username

**Common Error**: "All fields are required"
- **Solution**: Make sure all fields are filled out

---

### League Administrator Functions

#### Logging In as Administrator

1. Navigate to the login page
2. Enter username: **admin**
3. Enter password: **admin123**
4. Click "Login"
5. You will see the Administrator Dashboard

#### Creating a New League

**Note**: For this demo, a default league is already created. In a production system, administrators would create leagues here.

#### Registering a New Team

1. **Navigate to Teams Page**
   - From the dashboard, click "Teams" in the navigation bar
   - Or click "View Teams" from the dashboard

2. **Access Team Registration Form**
   - Click the "Register New Team" button (top right)

3. **Fill Out Team Information**
   - Enter **Team Name** (e.g., "Thunderbolts")
   - Select **League** from the dropdown
   - Click "Register Team"

4. **Verify Team Creation**
   - You will be redirected to the Teams page
   - Your new team should appear in the teams list
   - The team will show 0 wins, 0 losses, 0 ties initially

**Common Error**: "Team name may already exist in this league"
- **Solution**: Choose a different team name for this league

#### Scheduling a Game

1. **Navigate to Games Page**
   - Click "Games" in the navigation bar
   - Or click "View Games" from the dashboard

2. **Access Game Scheduling Form**
   - Click "Schedule New Game" button (top right)

3. **Fill Out Game Information**
   - Select **League** from the dropdown
   - Select **Home Team** (the team playing at home)
   - Select **Away Team** (the visiting team)
   - **Important**: Home and Away teams must be different
   - Enter **Game Date & Time** using the date/time picker
   - Enter **Location** (optional, e.g., "Main Field", "Court 1")

4. **Submit Game**
   - Click "Schedule Game"
   - You will be redirected to the Games page
   - The new game will appear with status "Scheduled"

**Common Error**: "Home and away teams must be different"
- **Solution**: Select two different teams

**Common Error**: "All required fields must be filled"
- **Solution**: Make sure League, Home Team, Away Team, and Date are selected/entered

#### Entering Game Scores

1. **Navigate to Games Page**
   - Click "Games" in the navigation bar

2. **Find the Completed Game**
   - Scroll through the games list
   - Find a game with status "Scheduled" that has been played

3. **Enter Scores**
   - Click the "Enter Score" button for the game
   - A modal window will open
   - Enter the **Home Team Score**
   - Enter the **Away Team Score**
   - Click "Save Scores"

4. **Verify Score Entry**
   - The game status will change to "Completed"
   - Scores will be displayed in the games table
   - Team statistics will be automatically updated
   - League standings will be automatically recalculated

**Tip**: After entering scores, check the Standings page to see updated rankings

---

### Team Manager Functions

#### Logging In as Team Manager

1. Register a new account with "Team Manager" role, or
2. Login with credentials provided by administrator

#### Registering Your Team

1. **Navigate to Teams Page**
   - From dashboard, click "Teams" in navigation

2. **Register New Team**
   - Click "Register New Team" button
   - Enter your **Team Name**
   - Select the **League**
   - Click "Register Team"
   - You will automatically be assigned as the team manager

3. **View Your Teams**
   - Your registered teams will appear in the Teams list
   - You can see wins, losses, ties, and statistics

#### Adding Players to Your Team

1. **Navigate to Your Team's Roster**
   - From Teams page, click "Roster" button next to your team
   - Or navigate to: Players?teamId=[your-team-id]

2. **Add a Player**
   - Click "Add Player" button
   - Select a **Player** from the dropdown (must be registered as PLAYER role)
   - Enter **Jersey Number**
   - Enter **Position** (optional, e.g., "Forward", "Guard")
   - Click "Add Player"

3. **Verify Player Addition**
   - The player will appear in your team roster
   - Player information includes jersey number, name, position, and join date

**Common Error**: "Player may already be on this team"
- **Solution**: Each player can only be on one team at a time

**Tip**: Players must be registered in the system with PLAYER role before they can be added to teams

#### Updating Game Scores (Team Manager)

Team Managers can update scores for games involving their teams:

1. **Navigate to Games Page**
   - Click "Games" in navigation

2. **Find Your Team's Game**
   - Look for games where your team is either home or away

3. **Enter Scores**
   - Click "Enter Score" button
   - Enter both team scores
   - Click "Save Scores"
   - Standings will automatically update

---

### Player Functions

#### Logging In as Player

1. Register a new account with "Player" role, or
2. Login with credentials provided by your team manager

#### Viewing Your Team Information

1. **Access Dashboard**
   - After login, you'll see your player dashboard

2. **View Upcoming Games**
   - The dashboard shows upcoming games
   - Click "View Games" for full schedule

3. **View Team Roster**
   - Navigate to Teams page
   - Find your team
   - Click "Roster" to see all team members

#### Viewing Game Schedules

1. **Navigate to Games Page**
   - Click "Games" in navigation bar

2. **View All Games**
   - See all scheduled and completed games
   - Completed games show final scores
   - Scheduled games show date, time, and location

---

### Public Viewer Functions

#### Viewing League Standings (No Login Required)

1. **Access Standings Page**
   - From home page, click "Standings" in navigation
   - Or navigate directly to: /standings

2. **Select League**
   - Use the dropdown to select a league
   - Standings will automatically load

3. **View Standings Table**
   - Teams are ranked by:
     - Number of wins (primary)
     - Point differential (secondary)
   - See wins, losses, ties, win percentage
   - See points for, points against, and point differential
   - Top 3 teams are highlighted with badges

#### Viewing Game Schedules (No Login Required)

Public viewers can see game schedules, but cannot modify any data. To view schedules, you would need to login or the system administrator would need to provide public access pages.

---

## Common Tasks

### Finding Your Team's Schedule

1. Login to your account
2. Navigate to "Games" page
3. Look for games where your team appears as Home or Away team
4. Games are sorted by date (most recent first)

### Checking League Standings

1. Navigate to "Standings" page (login not required)
2. Select your league from dropdown
3. View team rankings and statistics

### Viewing Team Roster

1. Navigate to "Teams" page
2. Find your team in the list
3. Click "Roster" button
4. View all active players on the team

### Updating Your Profile

**Note**: Profile editing is not implemented in this version. Contact your system administrator for profile updates.

---

## Tips and Troubleshooting

### General Tips

1. **Use Modern Browser**: For best experience, use Chrome, Firefox, Safari, or Edge
2. **Enable JavaScript**: The system requires JavaScript to function properly
3. **Clear Browser Cache**: If pages don't load correctly, try clearing your browser cache
4. **Check Internet Connection**: Ensure you have a stable internet connection

### Common Errors and Solutions

#### "Invalid username or password"
- **Cause**: Incorrect login credentials
- **Solution**: 
  - Double-check your username and password
  - Make sure Caps Lock is not enabled
  - Try resetting your password (if feature available)
  - Contact administrator if you forgot your credentials

#### "You do not have permission to perform this action"
- **Cause**: Your user role doesn't have access to this feature
- **Solution**: 
  - Contact your system administrator to upgrade your role
  - Check that you're logged in with the correct account

#### "Session expired"
- **Cause**: You've been inactive for too long (30 minutes)
- **Solution**: 
  - Log in again
  - Your session expires after 30 minutes of inactivity

#### "Database connection error"
- **Cause**: System database is unavailable
- **Solution**: 
  - Contact system administrator
  - Try again later

#### "Team name already exists"
- **Cause**: Another team in the same league has this name
- **Solution**: Choose a different team name

#### "Player already on team"
- **Cause**: Player is already assigned to this or another team
- **Solution**: 
  - Remove player from other team first
  - Or select a different player

### Best Practices

1. **Regular Score Updates**: Update game scores promptly after games complete
2. **Accurate Data Entry**: Double-check scores before submitting
3. **Team Roster Management**: Keep rosters up to date by adding/removing players as needed
4. **Schedule Planning**: Schedule games well in advance to avoid conflicts

### Mobile Device Usage

The system is fully responsive and works on mobile devices:

1. **Navigation**: Use the hamburger menu (☰) on mobile devices
2. **Tables**: Tables scroll horizontally on small screens
3. **Forms**: Forms are optimized for mobile input
4. **Touch-Friendly**: Buttons and links are sized for touch interaction

### Getting Help

If you encounter issues not covered in this manual:

1. Check this manual's troubleshooting section
2. Contact your system administrator
3. Check for system announcements or updates
4. Review error messages carefully - they often provide helpful information

---

## System Features Summary

### Available to All Users
- View league standings (public)
- View game schedules (when logged in)
- View team rosters (when logged in)

### Available to Team Managers
- Register teams
- Add/remove players from rosters
- Update game scores
- View team statistics

### Available to Administrators
- All Team Manager functions
- Create leagues
- Schedule games
- Manage all teams and players
- Full system access

---

## Conclusion

This user manual covers the essential functions of my Local Sports League Management System. I designed the system to be intuitive and user-friendly. If users have questions or need assistance, they should contact their system administrator.

**Remember**: 
- Always log out when finished
- Keep passwords secure
- Update game scores promptly
- Check standings regularly

Thank you for using my Local Sports League Management System!

**Author**: Jeyromy Metho

