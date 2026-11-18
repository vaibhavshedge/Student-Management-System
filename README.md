# 🎓 AI-Enhanced Student Management System

A full-stack web application developed using React.js, Java, Spring Boot, Hibernate, and PostgreSQL following a layered architecture. The project manages student records and academic information through RESTful APIs, with secure authentication and AI-powered student assistance using Google Gemini API.

---

## 📌 Project Overview

The AI-Enhanced Student Management System is designed to manage student records and academic information efficiently. It follows a layered architecture and demonstrates REST API development, database integration, secure authentication, and AI integration.

The application uses React.js for the frontend, Spring Boot for backend development, and PostgreSQL for data storage. Google Gemini API is integrated to provide AI-powered student assistance and academic recommendations.

---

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
- AI-Powered Student Assistance
- Academic Recommendations using Google Gemini API

---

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
- Google Gemini API

---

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

---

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

---

## 🔐 Security

- Spring Security for application security.
- JWT for token-based authentication.
- OAuth 2.0 for authorization and authentication integration.

---

## 🤖 AI Integration

Google Gemini API is integrated to provide:

- AI-powered student assistance.
- Academic recommendations.
- AI-based support for student-related queries.

---

## 🗄 Database

PostgreSQL is used to store and manage student records and academic information.

Hibernate and JDBC are used for database interaction and persistence.

---

## ▶ Running the Project

1. Clone the repository.

   ```bash
   git clone <repository-url>
   ```

2. Configure PostgreSQL database credentials in `application.properties`.

3. Configure the required Google Gemini API key.

4. Navigate to the backend directory and build the project using Maven.

   ```bash
   mvn clean install
   ```

5. Run `StudentManagementApplication`.

6. Navigate to the frontend directory, install dependencies, and start the React application.

   ```bash
   npm install
   npm start
   ```

7. Test the REST APIs using Postman and access the frontend application.

---

## 👨‍💻 Author

**Vaibhav Shedge**

- GitHub: [vaibhavshedge](https://github.com/vaibhavshedge)

---

⭐ If you find this project useful, consider giving it a star!
