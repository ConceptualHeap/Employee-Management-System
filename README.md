# Employee Management System

## Requirements
- Java JDK 8 or above
- Eclipse IDE (with Dynamic Web Project support)
- Apache Tomcat 11.x
- MySQL 8.x

## Setup Instructions

### 1. Database Setup
- Open MySQL and run the file: database/ems_db.sql
- This will create the database and all tables automatically

### 2. Configure DB connection
- Open: src/com/ems/util/DBUtil.java
- Change these lines to match your MySQL setup:
    private static final String USER = "root";
    private static final String PASS = "your_password";

### 3. Configure Email
- Open: src/com/ems/util/EmailSender.java
- Replace with your Gmail and App Password:
    private static final String FROM     = "your_email@gmail.com";
    private static final String PASSWORD = "your_app_password";

### 4. Import into Eclipse
- File → Import → Existing Projects into Workspace
- Select the project folder → Finish

### 5. Add Tomcat to Eclipse
- Window → Preferences → Server → Runtime Environments
- Add Apache Tomcat 11.x and point to your Tomcat folder

### 6. Run the project
- Right-click project → Run As → Run on Server
- Open browser: http://localhost:8080/EmployeeManagementSystem/

## Login Credentials
- Admin:    username: admin    password: com.ems.admin
- Employee: username: employee-email password: employee-email
