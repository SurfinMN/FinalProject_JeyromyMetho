# Local Sports League Management System

A comprehensive web-based system for managing local sports leagues, built with JSP/Servlets and MySQL.

**Author**: Jeyromy Metho

## Features

- **User Authentication & Authorization**: Multiple user roles (Admin, Team Manager, Player, Public Viewer)
- **Team Management**: Register teams, manage rosters, and track team information
- **Player Management**: Add players to teams, manage rosters, and track player statistics
- **Game Scheduling**: Schedule games, update scores, and manage game results
- **League Standings**: Automatic calculation and display of league standings
- **Responsive Design**: Mobile-friendly interface using Bootstrap 5
- **Session Management**: Secure session handling with role-based access control

## Technology Stack

- **Backend**: Java Servlets & JSP
- **Database**: MySQL
- **Frontend**: Bootstrap 5, HTML5, CSS3, JavaScript
- **Server**: Apache Tomcat (or compatible servlet container)

## Prerequisites

- Java JDK 8 or higher
- MySQL 5.7 or higher
- Apache Tomcat 9.0 or higher
- MySQL JDBC Driver (mysql-connector-java-8.0.xx.jar)

## Installation

### 1. Database Setup

1. Create MySQL database:
   ```sql
   mysql -u root -p < database/schema.sql
   ```

2. Update database credentials in `src/main/java/com/sportsleague/util/DBConnection.java`:
   ```java
   private static final String DB_USER = "my_username";
   private static final String DB_PASSWORD = "my_password";
   ```

### 2. Project Setup

1. Import the project into your IDE (Eclipse, IntelliJ, etc.)
2. Add MySQL JDBC driver to your project's classpath
3. Configure your servlet container (Tomcat) to deploy the application
4. Deploy the application to your servlet container

### 3. Default Login Credentials

- **Username**: admin
- **Password**: admin123

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/sportsleague/
│   │       ├── dao/          # Data Access Objects
│   │       ├── model/         # Model classes
│   │       ├── servlet/       # Servlet classes
│   │       ├── filter/        # Filter classes
│   │       └── util/          # Utility classes
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml        # Web application configuration
│       └── *.jsp             # JSP pages
database/
└── schema.sql                 # Database schema
```

## User Roles

1. **ADMIN**: Full system access - can create leagues, teams, schedule games, and manage all data
2. **TEAM_MANAGER**: Can register teams, manage rosters, and update game scores
3. **PLAYER**: Can view team information and game schedules
4. **PUBLIC**: Can view public information like standings and schedules

## Usage

1. Start my MySQL server
2. Start my servlet container (Tomcat)
3. Access the application at: `http://localhost:8080/my-app-name`
4. Login with default admin credentials or register a new account

## Notes

- Passwords are stored in plain text for this demo. In production, use password hashing (BCrypt, etc.)
- The application uses session-based authentication
- All database operations include error handling
- The system automatically calculates standings when game scores are updated

## Author

Jeyromy Metho
Created for CIS 175 Final Project

