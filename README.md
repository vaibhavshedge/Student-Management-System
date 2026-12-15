# Student Management System

A full-stack web application developed using React.js, Java, Spring Boot, Hibernate, and PostgreSQL following a layered architecture. The project manages student records and academic information through RESTful APIs with secure authentication and database integration.

---

## 📌 Project Overview

The Student Management System is designed to manage student records and academic information efficiently. It follows a layered architecture and demonstrates REST API development, database integration, and secure authentication.

The application uses React.js for the frontend, Spring Boot for backend development, and PostgreSQL for data storage.

## ✨ Features

- Student Record Management
- RESTful CRUD APIs
- Interactive React.js User Interface
- Layered Architecture
- Spring Boot Backend
- Spring Security Integration
- JWT-Based Authentication
- OAuth 2.0 Integration
- Hibernate ORM
- PostgreSQL Database Integration
- JDBC Database Connectivity

## 🛠 Tech Stack

- Java
- React.js
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT
- OAuth 2.0
- Hibernate
- JDBC
- PostgreSQL
- Maven

## 📂 Project Structure

```text
src
├── frontend
│   └── React.js Application
│
└── backend
    └── src
        └── main
            ├── java
            │   └── com.sms
            │       ├── controller
            │       ├── service
            │       ├── dao
            │       ├── repository
            │       ├── dto
            │       ├── response
            │       ├── exception
            │       └── StudentManagementApplication
            │
            └── resources
                └── application.properties
```

## 🏗 Architecture

```text
React.js Frontend
       │
       ▼
Spring Boot REST APIs
       │
       ▼
Controller
       │
       ▼
Service Interface
       │
       ▼
Service Implementation
       │
       ▼
Repository (Spring Data JPA)
       │
       ▼
Hibernate ORM
       │
       ▼
PostgreSQL Database
```

## 🔐 Security

- Spring Security for application security.
- JWT for token-based authentication.
- OAuth 2.0 for authentication and authorization integration.

## 🗄 Database

PostgreSQL is used to store and manage student records and academic information.

Hibernate and JDBC are used for database interaction and persistence.

## ▶ Running the Project

1. Clone the repository.

   ```bash
   git clone <repository-url>
   ```

2. Configure PostgreSQL database credentials in `application.properties`.
3. Navigate to the backend directory and build the project using Maven.

   ```bash
   mvn clean install
   ```

4. Run `StudentManagementApplication`.
5. Navigate to the frontend directory and install dependencies.

   ```bash
   npm install
   ```

6. Start the React application.

   ```bash
   npm start
   ```

7. Test REST APIs using Postman and access the frontend application.

---

## 👨‍💻 Author

**Vaibhav Shedge**

- GitHub: [vaibhavshedge](https://github.com/vaibhavshedge)

---

⭐ If you find this project useful, consider giving it a star!
