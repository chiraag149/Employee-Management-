# 👨‍💼 Employee Management System

A Java-based **Employee Management System** that allows users to manage employee records efficiently using **Java Swing**, **JDBC**, and **MySQL Database**. The application provides an intuitive graphical interface for performing CRUD (Create, Read, Update, Delete) operations on employee data.

---

## 📌 Overview

The Employee Management System is a desktop application developed to simplify employee record management. It demonstrates the use of Java GUI programming, database connectivity, and object-oriented programming principles.

The application enables users to:

- Add new employees
- View employee records
- Update employee information
- Delete employee records
- Store employee details securely in a MySQL database

---

## ✨ Features

- ➕ Add Employee
- 📋 View All Employees
- ✏️ Update Employee Details
- ❌ Delete Employee Records
- 💾 MySQL Database Integration
- 🔍 Search and Retrieve Employee Information
- 🖥️ Simple and User-Friendly Interface

---

## 🛠 Technologies Used

- Java
- Java Swing
- JDBC (Java Database Connectivity)
- MySQL
- SQL
- Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```
EmployeeManagementSystem/
│
├── src/
│   ├── DBConnection.java
│   ├── Employee.java
│   ├── EmployeeDAO.java
│   └── EmployeeManagementSystem.java
│
├── mysql-connector-j-8.2.0.jar
├── .gitignore
├── README.md
└── EmployeeManagementSystem.iml
```

---

## 📋 Employee Information

Each employee record contains:

- Employee ID
- Name
- Department
- Designation
- Salary
- Phone Number
- Email Address
- Address

---

## ⚙️ Prerequisites

Before running the project, make sure you have:

- Java JDK 17 or above
- MySQL Server
- MySQL Connector/J
- IntelliJ IDEA or Eclipse

---

## 🗄 Database Setup

1. Create a MySQL database.

```sql
CREATE DATABASE employee_management;
```

2. Create the employee table.

```sql
CREATE TABLE employees (
    employeeId INT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(100),
    designation VARCHAR(100),
    salary DOUBLE,
    phone VARCHAR(20),
    email VARCHAR(100),
    address VARCHAR(255)
);
```

3. Update the database credentials inside `DBConnection.java`.

Example:

```java
String url = "jdbc:mysql://localhost:3306/employee_management";
String username = "root";
String password = "your_password";
```

---

## ▶️ Running the Project

1. Clone the repository

```bash
git clone https://github.com/chiraag149/EmployeeManagementSystem.git
```

2. Open the project in IntelliJ IDEA or Eclipse.

3. Add the MySQL Connector JAR to the project's libraries.

4. Configure the database credentials.

5. Run

```
EmployeeManagementSystem.java
```

---


## 🚀 Future Enhancements

- Employee Login System
- Attendance Management
- Leave Management
- Payroll Module
- Department Management
- Role-Based Authentication
- Export Employee Data to PDF/Excel
- Search and Filter Employees
- Dashboard with Statistics

---

## 🎯 Learning Outcomes

This project demonstrates:

- Java Swing GUI Development
- JDBC Connectivity
- MySQL Database Operations
- CRUD Operations
- Exception Handling
- Object-Oriented Programming
- Data Persistence

---

## 👨‍💻 Author

**Chiraag Mittal**

B.E. Computer Science Engineering

BMS Institute of Technology & Management

GitHub: https://github.com/chiraag149

---

## ⭐ If you found this project useful

Give this repository a ⭐ on GitHub!

---

## 📄 License

This project is developed for educational and learning purposes.
