# Student Marks Management System (Spring MVC CRUD)

A full-stack web application built using **Spring Boot**, **Spring MVC**, **Thymeleaf**, **Spring JDBC (`JdbcTemplate`)**, and **MySQL**. It implements complete CRUD (Create, Read, Update, Delete) operations following a clean layered architecture (`Model` - `DAO` - `Service` - `Controller`).

## Key Features
- **Add Student Records:** Insert student details including Roll Number (`urno`), Name, and marks for Physics, Chemistry, and Mathematics with input validation.
- **View & Search Records:** Display all student records in a unified dashboard or dynamically search specific records by Roll Number.
- **Automated Score Aggregation:** Automatically computes numeric total marks across subjects.
- **Update & Delete:** Seamlessly modify existing marks or remove student records from the database with status feedback.
- **Layered Architecture:** Clean separation of concerns across Controller, Service, DAO, and Model layers.

## Tech Stack
- **Backend:** Java 21, Spring Boot, Spring Web MVC, Spring JDBC (`JdbcTemplate`)
- **Frontend:** Thymeleaf, HTML5, CSS3
- **Database:** MySQL
- **Build Tool & Server:** Maven, Embedded Apache Tomcat

## Project Architecture
```text
src/main/java/com/example/demo
├── controller   # Handles HTTP requests and maps views (HomeController)
├── service      # Business logic and validation layer
├── dao          # Database interaction using JdbcTemplate & SQL queries
└── model        # Entity/POJO classes representing Student records
