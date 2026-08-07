# 🎓 Student Management System

A backend REST API developed using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL following a layered architecture. The project manages students, departments, faculty, courses, and enrollments through RESTful CRUD APIs.

---

## 📌 Project Overview

The Student Management System is designed to perform CRUD operations on multiple entities while following a clean layered architecture. It demonstrates the use of Spring Boot, Spring Data JPA, Hibernate ORM, custom repository queries, reusable API responses, and global exception handling.

---

## ✨ Features

- RESTful CRUD APIs
- Layered Architecture
- Spring Data JPA Repository
- Hibernate ORM
- PostgreSQL Database Integration
- Entity Relationships
- Derived Query Methods
- Custom JPQL Queries
- Generic API Response Structure
- Custom Exception Handling
- Global Exception Handler

---

## 🛠 Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok

---

## 📂 Project Structure

```
src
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
    └── resources
        └── application.properties
```

---

## 🏗 Architecture

```
Client
   │
Controller
   │
Service Interface
   │
Service Implementation (DAO)
   │
Repository
   │
PostgreSQL Database
```

---

## 🗄 Entities

- Student
- Department
- Faculty
- Course
- Enrollment

---

## 🔗 Relationships

- Department → Students
- Department → Faculty
- Faculty → Courses
- Student → Enrollments
- Course → Enrollments

---

## 📦 API Response Structure

```json
{
  "statusCode": 200,
  "message": "Success",
  "data": {}
}
```

---

## 🚨 Exception Handling

- Custom Exception Classes
- Global Exception Handler using `@ControllerAdvice`

---

## ▶ Running the Project

1. Clone the repository.
2. Configure PostgreSQL in `application.properties`.
3. Build the project using Maven.
4. Run `StudentManagementApplication`.
5. Test the APIs using Postman.

---

## 👨‍💻 Author

**Vaibhav Shedge**
