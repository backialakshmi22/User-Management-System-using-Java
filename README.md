# User Management System using Java JDBC and MySQL

##  Project Description
This is a simple console-based User Management System built using Java and MySQL.  
The project allows users to Register and Login using JDBC database connection.

---

##  Features
- User Registration
- User Login Authentication
- MySQL Database Storage
- JDBC Connection
- Console-based interface

---

## Technologies Used
- Java
- JDBC
- MySQL
- SQL
- Eclipse / IntelliJ IDE

---

##  Project Structure

src  
├── Main.java  
├── dao  
│   └── UserDAO.java  
├── service  
│   └── UserService.java  
└── util  
    └── DBConnection.java  

---

##  Database Setup

```sql
CREATE DATABASE user_management;
USE user_management;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(255)
);