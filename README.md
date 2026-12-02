# BloodCare – Blood Donor Management System

BloodCare is a simple web-based Blood Donor Management System. It provides donor registration and login, donor searching by blood group and city, and an admin login/dashboard for managing donor information.

## Technology Stack

- Frontend: HTML, CSS, JavaScript
- Backend: Java Servlets (`HttpServlet`)
- Architecture: MVC
- Database: MySQL
- Database connectivity: JDBC
- Server: Apache Tomcat 9
- Frontend editor: Visual Studio Code
- Backend IDE: Eclipse
- JSP: Not used

## Screenshots

The following screenshots show the current user interface.

### 1. Home Page
![BloodCare home page](screenshots/01-homepage.jpg)

### 2. Donor Registration
![Donor registration page](screenshots/02-donor-registration.jpg)

### 3. Donor Login
![Donor login page](screenshots/03-donor-login.jpg)

### 4. Search Blood Donors
![Search donors page](screenshots/04-search-donors.jpg)

### 5. Admin Login
![Admin login page](screenshots/05-admin-login.jpg)

### 6. Admin Dashboard
![Admin dashboard](screenshots/06-admin-dashboard.jpg)

## Main Features Shown

1. Home page with project information and donor registration links.
2. Donor registration with personal details and blood group.
3. Donor login.
4. Search donors using blood group and city.
5. Admin login.
6. Admin dashboard with options to view all donors and search donors.

## Suggested Project Structure

```text
BloodCare/
├── frontend/
│   ├── index.html
│   ├── register.html
│   ├── login.html
│   ├── search-donors.html
│   ├── admin-login.html
│   ├── admin-dashboard.html
│   ├── css/
│   └── js/
├── backend/                         (Eclipse Dynamic Web Project)
│   └── src/
│       └── com/bloodcare/
│           ├── controller/
│           ├── model/
│           ├── dao/
│           └── service/
└── database/
    └── blood_donor_db.sql
```

This is a suggested structure. Keep your actual filenames, package names, and servlet mappings if they are different.

## Database Setup

1. Start MySQL Server.
2. Open MySQL Workbench or the MySQL command line.
3. Run the script `database/blood_donor_db.sql`.
4. The script creates the `blood_donor_db` database and the `donors` and `admins` tables.
5. Configure the JDBC URL, username, and password in your Java database connection class.

Example JDBC settings:

```java
String url = "jdbc:mysql://localhost:3306/blood_donor_db";
String username = "root";
String password = "YOUR_MYSQL_PASSWORD";
```

Add MySQL Connector/J to the Eclipse project's build path or deployment libraries.

## Running the Project

1. Open the backend Dynamic Web Project in Eclipse.
2. Configure Apache Tomcat 9 in Eclipse.
3. Add the MySQL Connector/J library.
4. Update the database connection details.
5. Run the backend project on Tomcat 9.
6. Open the frontend pages and ensure each form's `action` points to the correct Tomcat context path and servlet mapping.

Example form action (change the project name and servlet mapping to match your setup):

```html
<form action="http://localhost:8080/YourProjectName/DonorRegisterServlet" method="post">
```

## Important Security Notes

- Store password hashes, never plain-text passwords.
- Use `PreparedStatement` for SQL queries.
- Validate submitted data in the servlet as well as in JavaScript.
- Do not commit database passwords or real donor personal information to source control.
- Obtain consent before storing or sharing donor contact information.

## Project Details

- **Project name:** BloodCare – Blood Donor Management System
- **Database name:** `blood_donor_db`
- **Backend:** Java MVC with `HttpServlet`
- **Server:** Apache Tomcat 9
