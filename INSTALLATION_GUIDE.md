# Installation Guide
## Local Sports League Management System

**Author**: Jeyromy Metho

### Prerequisites

Before installing my system, ensure you have the following software installed:

1. **Java Development Kit (JDK) 8 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **MySQL Server 5.7 or higher**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Verify installation: `mysql --version`

3. **Apache Tomcat 9.0 or higher**
   - Download from: https://tomcat.apache.org/download-90.cgi
   - Extract to a directory (e.g., C:\apache-tomcat-9.0 or /opt/tomcat)

4. **MySQL JDBC Driver**
   - Download mysql-connector-java-8.0.xx.jar from: https://dev.mysql.com/downloads/connector/j/
   - Or use Maven dependency (if using Maven)

5. **IDE (Optional but Recommended)**
   - Eclipse IDE for Enterprise Java Developers
   - IntelliJ IDEA
   - NetBeans

---

## Installation Steps

### Step 1: Database Setup

1. **Start MySQL Server**
   ```bash
   # Windows (if installed as service, it starts automatically)
   # Linux/Mac
   sudo systemctl start mysql
   # or
   sudo service mysql start
   ```

2. **Create Database**
   ```bash
   mysql -u root -p
   ```
   Then run:
   ```sql
   source database/schema.sql
   ```
   Or manually:
   ```bash
   mysql -u root -p < database/schema.sql
   ```

3. **Verify Database Creation**
   ```sql
   USE sports_league_db;
   SHOW TABLES;
   SELECT * FROM users;
   ```

4. **Update Database Credentials**
   - Open: `src/main/java/com/sportsleague/util/DBConnection.java`
   - Update the following lines:
     ```java
     private static final String DB_USER = "root";  // Change to my MySQL username
     private static final String DB_PASSWORD = "my_password";  // Change to my MySQL password
     ```

---

### Step 2: Project Setup (Eclipse)

1. **Import Project**
   - Open Eclipse IDE
   - File → Import → General → Existing Projects into Workspace
   - Select the project directory
   - Click Finish

2. **Configure Build Path**
   - Right-click project → Properties
   - Java Build Path → Libraries
   - Add External JARs → Select mysql-connector-java-8.0.xx.jar

3. **Configure Server**
   - Window → Show View → Servers
   - Right-click → New → Server
   - Select "Tomcat v9.0 Server"
   - Browse to your Tomcat installation directory
   - Click Next → Add the project → Finish

4. **Deploy Application**
   - Right-click on the server → Start
   - Wait for server to start
   - Application will be automatically deployed

---

### Step 2: Project Setup (IntelliJ IDEA)

1. **Open Project**
   - File → Open → Select project directory
   - Choose "Import project from external model" → Maven (if using pom.xml)

2. **Configure SDK**
   - File → Project Structure → Project
   - Set Project SDK to Java 8 or higher

3. **Add MySQL Driver**
   - File → Project Structure → Libraries
   - Click + → Java → Select mysql-connector-java-8.0.xx.jar

4. **Configure Tomcat**
   - Run → Edit Configurations
   - Click + → Tomcat Server → Local
   - Configure:
     - Name: Tomcat 9.0
     - Application server: Browse to Tomcat directory
     - Deployment: Add → Artifact → Select war:exploded
   - Click OK

5. **Run Application**
   - Click Run button or Shift+F10
   - Application will start on configured port (default: 8080)

---

### Step 2: Project Setup (Maven Command Line)

1. **Build Project**
   ```bash
   cd "Finals CIS 153"
   mvn clean package
   ```

2. **Deploy WAR File**
   - Copy `target/sports-league-management-1.0.0.war` to Tomcat's `webapps` directory
   - Rename to `sportsleague.war` (optional)

3. **Start Tomcat**
   ```bash
   # Windows
   catalina.bat start
   
   # Linux/Mac
   ./catalina.sh start
   ```

---

### Step 3: Access Application

1. **Open Web Browser**
   - Navigate to: `http://localhost:8080/sportsleague`
   - Or: `http://localhost:8080/sports-league-management-1.0.0`

2. **Default Login Credentials**
   - Username: `admin`
   - Password: `admin123`

---

## Configuration

### Database Connection

Edit `src/main/java/com/sportsleague/util/DBConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/sports_league_db";
private static final String DB_USER = "my_username";
private static final String DB_PASSWORD = "my_password";
```

### Server Port

To change Tomcat port, edit `conf/server.xml`:

```xml
<Connector port="8080" protocol="HTTP/1.1"
           connectionTimeout="20000"
           redirectPort="8443" />
```

Change `port="8080"` to your desired port.

---

## Troubleshooting

### Database Connection Errors

**Error**: "Communications link failure"
- **Solution**: 
  - Verify MySQL server is running
  - Check database credentials in DBConnection.java
  - Ensure database `sports_league_db` exists

**Error**: "Access denied for user"
- **Solution**: 
  - Verify MySQL username and password
  - Grant privileges: `GRANT ALL ON sports_league_db.* TO 'username'@'localhost';`

### Server Startup Issues

**Error**: "Port 8080 already in use"
- **Solution**: 
  - Change Tomcat port in server.xml
  - Or stop the application using port 8080

**Error**: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
- **Solution**: 
  - Ensure MySQL JDBC driver is in classpath
  - Add to WEB-INF/lib directory
  - Or configure in IDE build path

### Application Errors

**Error**: "404 Not Found"
- **Solution**: 
  - Verify application deployed successfully
  - Check Tomcat logs: `logs/catalina.out`
  - Verify context path in URL

**Error**: "Session expired"
- **Solution**: 
  - Session timeout is 30 minutes
  - Login again to create new session

---

## Verification Checklist

- [ ] MySQL server is running
- [ ] Database `sports_league_db` is created
- [ ] Database tables are created (users, teams, players, games, etc.)
- [ ] Default admin user exists in database
- [ ] MySQL JDBC driver is in classpath
- [ ] Database credentials are correct in DBConnection.java
- [ ] Tomcat server is running
- [ ] Application is deployed to Tomcat
- [ ] Can access home page at http://localhost:8080/[app-name]
- [ ] Can login with admin/admin123

---

## Next Steps

After successful installation:

1. **Create Additional Users**
   - Register new accounts through the web interface
   - Or insert directly into database

2. **Create Leagues**
   - Login as admin
   - Create leagues as needed (or use default league)

3. **Register Teams**
   - Team managers can register teams
   - Or admin can register teams

4. **Add Players**
   - Register players first
   - Then add them to teams

5. **Schedule Games**
   - Admin can schedule games
   - Enter scores after games complete

---

## Support

For issues or questions:
1. Check this installation guide
2. Review README.md
3. Check application logs in Tomcat's logs directory
4. Review database logs
5. Contact me (Jeyromy Metho) or system administrator

---

## Security Notes

**Important**: This is my demo/educational application. For production use, I should:

1. **Hash Passwords**: Implement password hashing (BCrypt, Argon2)
2. **Use Prepared Statements**: Already implemented ✓
3. **Input Validation**: Add server-side validation
4. **HTTPS**: Use HTTPS in production
5. **SQL Injection**: Use parameterized queries (already implemented ✓)
6. **XSS Protection**: Sanitize user input
7. **Session Security**: Implement secure session management
8. **Database Security**: Use least-privilege database user

---

**Installation Complete!**

You should now be able to access and use the Local Sports League Management System.

