<div align="center">

# 🎓 Student Registration & Marks Management System 2.0

**A full-stack Spring Boot & Spring MVC CRUD web application built with layered enterprise architecture, Thymeleaf, Spring JDBC (`JdbcTemplate`), and MySQL.**

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring MVC](https://img.shields.io/badge/Spring_MVC-Web-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)](https://www.thymeleaf.org/)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)

[Report Bug](https://github.com/DhruvRawat19/Student-Registration-System-2.0/issues) · [Request Feature](https://github.com/DhruvRawat19/Student-Registration-System-2.0/issues)

</div>

---

## 📌 Overview

**Student Registration System 2.0** is a multi-layered web application designed to streamline academic record management. Upgraded from a classic Servlet-JDBC workflow into a structured **Spring Boot & Spring MVC** architecture, the application supports complete **CRUD (Create, Read, Update, Delete)** operations, dynamic roll-number search, input validation, and real-time aggregate score calculation across core science subjects.

---

## ✨ Key Features

- **➕ Student Registration & Validation:** Add new student records (`urno`, `uname`, `uphy`, `uche`, `umaths`) with server-side validation to prevent empty or null entries.
- **📊 Unified Records Dashboard (`showall`):** View all registered students in a clean, cohesive UI with real-time database synchronization after every insert, update, or delete action.
- **🔍 Dynamic Roll Number Search:** Query individual student records dynamically by Roll Number (`urno`) without hardcoded placeholders.
- **🧮 Automated Score Aggregation:** Computes accurate numeric total marks across Physics, Chemistry, and Mathematics.
- **✏️ Seamless Update & Delete Flows:** Modify subject marks or remove records cleanly with clear user status feedback.
- **🏗️ Layered Enterprise Design:** Strict separation of concerns across **Controller**, **Service**, **DAO**, and **Model** layers using Spring Dependency Injection (`@Autowired`) and `JdbcTemplate`.

---

## 🛠️ Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Language** | Java 21 |
| **Backend Framework** | Spring Boot, Spring Web MVC, Spring JDBC (`JdbcTemplate`) |
| **Frontend / View Engine** | Thymeleaf, HTML5, CSS3 |
| **Database** | MySQL |
| **Build & Runtime** | Apache Maven, Embedded Apache Tomcat |
| **IDE & Tools** | Spring Tool Suite (STS 5.4.0), MySQL Workbench, Git |

---

## 📂 Project Architecture

```text
Student-Registration-System-2.0/
├── src/main/java/com/example/demo/
│   ├── controller/
│   │   └── HomeController.java       # Maps HTTP routes (/insert, /search, /update, /delete, /showall)
│   ├── service/
│   │   ├── StudentService.java       # Service interface defining business operations
│   │   └── StudentServiceImpl.java   # Business logic and validation layer
│   ├── dao/
│   │   ├── StudentDao.java           # Data Access Object interface
│   │   └── StudentDaoImpl.java       # SQL execution using Spring JdbcTemplate
│   └── model/
│       └── Student.java              # POJO / Entity class representing student records
├── src/main/resources/
│   ├── templates/
│   │   ├── home.html                 # Main dashboard & unified view
│   │   ├── insert.html               # Student registration form
│   │   ├── search.html               # Dynamic roll number search view
│   │   ├── update.html               # Record modification form
│   │   └── delete.html               # Record deletion view
│   └── application.properties        # Server and MySQL datasource configuration
└── pom.xml                           # Maven dependencies and build configuration
