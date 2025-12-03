# Quick Start - Running the Application

## Current Status

✅ Java is installed (version 17)
❌ Maven is not installed
❓ MySQL status unknown
❓ Tomcat status unknown

## Recommended Approach: Use an IDE

The easiest way to run this application is using an IDE:

### Option 1: Eclipse IDE (Recommended for beginners)

1. **Download Eclipse**:
   - Go to: https://www.eclipse.org/downloads/
   - Download "Eclipse IDE for Enterprise Java and Web Developers"

2. **Import Project**:
   - Open Eclipse
   - File → Import → General → Existing Projects into Workspace
   - Browse to: `/Users/methojey_13/Downloads/Finals CIS 153`
   - Click Finish

3. **Add MySQL Driver**:
   - Download: https://dev.mysql.com/downloads/connector/j/
   - Get: `mysql-connector-java-8.0.xx.jar`
   - Right-click project → Properties → Java Build Path → Libraries
   - Add External JARs → Select the MySQL connector JAR

4. **Configure Tomcat**:
   - Download Tomcat: https://tomcat.apache.org/download-90.cgi
   - In Eclipse: Window → Show View → Servers
   - Right-click → New → Server → Tomcat v9.0 Server
   - Browse to Tomcat installation folder
   - Add project to server

5. **Start Server**:
   - Right-click Tomcat server → Start
   - Open browser: `http://localhost:8080/[project-name]`

### Option 2: IntelliJ IDEA

1. **Download IntelliJ IDEA**:
   - Go to: https://www.jetbrains.com/idea/download/
   - Download Community Edition (free)

2. **Open Project**:
   - File → Open → Select project folder

3. **Configure**:
   - File → Project Structure → Project SDK → Select Java 17
   - Add MySQL driver to Libraries
   - Configure Tomcat server (Run → Edit Configurations)

4. **Run**:
   - Click Run button
   - Application starts automatically

## Before Running - Database Setup

**IMPORTANT**: You must set up the database first!

1. **Install MySQL** (if not installed):
   ```bash
   brew install mysql
   # Or download from: https://dev.mysql.com/downloads/mysql/
   ```

2. **Start MySQL**:
   ```bash
   brew services start mysql
   # Or: mysql.server start
   ```

3. **Create Database**:
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   
   If prompted for password, enter your MySQL root password.

4. **Verify**:
   ```bash
   mysql -u root -p -e "USE sports_league_db; SHOW TABLES;"
   ```

5. **Update Credentials** (if needed):
   - Edit: `src/main/java/com/sportsleague/util/DBConnection.java`
   - Change `DB_USER` and `DB_PASSWORD` if different from "root"/"root"

## Default Login

Once running, use these credentials:
- **Username**: `admin`
- **Password**: `admin123`

## Troubleshooting

### "Cannot connect to database"
- Make sure MySQL is running: `brew services list | grep mysql`
- Check credentials in `DBConnection.java`
- Verify database exists: `mysql -u root -p -e "SHOW DATABASES;"`

### "Port 8080 already in use"
- Change Tomcat port in server configuration
- Or stop other application using port 8080

### "ClassNotFoundException: MySQL Driver"
- Make sure MySQL connector JAR is in classpath
- In Eclipse: Add to Build Path
- In IntelliJ: Add to Libraries

## Next Steps

1. ✅ Set up MySQL database
2. ✅ Install IDE (Eclipse or IntelliJ)
3. ✅ Download MySQL JDBC driver
4. ✅ Download and configure Tomcat
5. ✅ Import project into IDE
6. ✅ Add MySQL driver to project
7. ✅ Configure Tomcat server
8. ✅ Run application
9. ✅ Test with admin login

---

**Need Help?** Check `INSTALLATION_GUIDE.md` for detailed instructions.

