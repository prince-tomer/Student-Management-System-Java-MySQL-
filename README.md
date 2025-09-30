# Student Management System (Java + MySQL)

A simple **console-based Student Management System** built using **Java** and **MySQL**.  

## 🚀 Features
- Add Student
- View All Students
- Update Student
- Delete Student

## 🗄️ Database Setup
```sql
CREATE DATABASE studentdb;
USE studentdb;
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    course VARCHAR(100),
    marks INT
);
