# How to Run the Local Sports League Management System

## Quick Start Guide

### Prerequisites Check

Before running the application, ensure you have:

1. **MySQL Server** running
2. **Java JDK 8+** installed
3. **Apache Tomcat 9.0+** installed
4. **MySQL JDBC Driver** (mysql-connector-java-8.0.xx.jar)

### Step 1: Set Up Database

1. **Start MySQL Server**:
   ```bash
   # On macOS with Homebrew:
   brew services start mysql
   
   # Or manually:
   mysql.server start
   ```

2. **Create Database**:
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   
   Or manually:
   ```bash
   mysql -u root -p
   ```
   Then run:
   ```sql
   source database/schema.sql
   ```

3. **Verify Database**:
   ```sql
   USE sports_league_db;
   SHOW TABLES;
   SELECT * FROM users;
   ```

4. **Update Database Credentials** (if needed):
   - Edit `src/main/java/com/sportsleague/util/DBConnection.java`
   - Update `DB_USER` and `DB_PASSWORD` if your MySQL credentials differ

### Step 2: Set Up Tomcat

#### Option A: Using Eclipse IDE

1. **Import Project**:
   - File → Import → Existing Projects into Workspace
   - Select project folder

2. **Add MySQL Driver**:
   - Right-click project → Properties
   - Java Build Path → Libraries → Add External JARs
   - Select `mysql-connector-java-8.0.xx.jar`

3. **Configure Tomcat Server**:
   - Window → Show View → Servers
   - Right-click → New → Server
   - Select "Tomcat v9.0 Server"
   - Browse to Tomcat installation
   - Add project to server

4. **Run**:
   - Right-click server → Start
   - Open browser: `http://localhost:8080/[project-name]`

#### Option B: Using IntelliJ IDEA

1. **Open Project**:
   - File → Open → Select project folder

2. **Configure SDK**:
   - File → Project Structure → Project
   - Set Project SDK to Java 8+

3. **Add MySQL Driver**:
   - File → Project Structure → Libraries
   - Click + → Java → Select mysql-connector-java-8.0.xx.jar

4. **Configure Tomcat**:
   - Run → Edit Configurations
   - Click + → Tomcat Server → Local
   - Application server: Browse to Tomcat
   - Deployment: Add → Artifact → war:exploded

5. **Run**:
   - Click Run button (Shift+F10)
   - Application starts on http://localhost:8080

#### Option C: Using Maven Command Line

1. **Build Project**:
   ```bash
   cd "/Users/methojey_13/Downloads/Finals CIS 153"
   mvn clean package
   ```

2. **Copy WAR to Tomcat**:
   ```bash
   cp target/sports-league-management-1.0.0.war $CATALINA_HOME/webapps/sportsleague.war
   ```

3. **Start Tomcat**:
   ```bash
   $CATALINA_HOME/bin/startup.sh
   # Or on Windows:
   $CATALINA_HOME\bin\startup.bat
   ```

4. **Access Application**:
   - Open browser: `http://localhost:8080/sportsleague`

### Step 3: Access the Application

1. **Open Browser**:
   - Navigate to: `http://localhost:8080/[your-app-name]`

2. **Default Login**:
   - Username: `admin`
   - Password: `admin123`

3. **Test Features**:
   - Register new users
   - Create teams
   - Add players
   - Schedule games
   - Enter scores
   - View standings

### Troubleshooting

#### Database Connection Error

**Error**: "Communications link failure"

**Solution**:
- Verify MySQL is running: `mysql.server status`
- Check credentials in `DBConnection.java`
- Ensure database exists: `mysql -u root -p -e "SHOW DATABASES;"`

#### Port Already in Use

**Error**: "Port 8080 already in use"

**Solution**:
- Change Tomcat port in `conf/server.xml`
- Or stop other application using port 8080

#### ClassNotFoundException: MySQL Driver

**Error**: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"

**Solution**:
- Add MySQL JDBC driver to project classpath
- Place `mysql-connector-java-8.0.xx.jar` in `WEB-INF/lib/` folder
- Or add to IDE build path

#### 404 Not Found

**Error**: "404 - The requested resource is not available"

**Solution**:
- Verify application deployed successfully
- Check Tomcat logs: `logs/catalina.out`
- Ensure context path is correct in URL

### Quick Test Commands

```bash
# Check MySQL
mysql -u root -p -e "USE sports_league_db; SELECT * FROM users;"

# Check Java
java -version
javac -version

# Check Tomcat (if installed)
$CATALINA_HOME/bin/version.sh
```

### Default Credentials

- **Admin**: username=`admin`, password=`admin123`
- **Database**: `sports_league_db`
- **Default Port**: `8080`

---

**Note**: Make sure MySQL server is running before starting the application!

