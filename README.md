# 🚀 User Tracking System

A Spring Boot REST API application for managing users in a record system with administrative capabilities for user management and control.

---

## 📌 Overview

This project demonstrates a layered REST API architecture using:

- Controller → Service → Repository → Database
- DTO-based request/response handling
- Custom exception handling with proper HTTP status codes
- Soft delete implementation
- Role-based logic separation (User & Admin)

---

## 👤 User Features

- **User Registration** – Sign up with username and password
- **User Authentication** – Login with credentials
- **Account Status Handling** – Supports ACTIVE / BLOCK status
- **Soft Delete** – Users can be marked as deleted instead of permanent removal

---

## 👮 Admin Features

- **View All Users** – Retrieve all active users
- **Search User** – Find specific users by username
- **Block User** – Restrict user login access
- **Unblock User** – Restore user access
- **Delete User** – Soft delete user accounts
- **User Status Management** – Update user account state

---

## 🛠 Tech Stack

| Technology | Version |
|------------|----------|
| Framework  | Spring Boot 4.0.3 |
| Language   | Java 17 |
| Database   | MySQL |
| Build Tool | Maven |
| Architecture | REST API (MVC Pattern) |
| Data Access | JdbcTemplate |

---

## 🏗 Architecture

This project follows a clean layered architecture:
- Controller → Service → Repository → Database



- Controllers handle HTTP requests
- Services contain business logic
- Repository handles database operations
- DTOs protect internal entity structure

---

## 🔐 HTTP Status Codes Used

- `200 OK` – Successful request
- `401 Unauthorized` – Invalid login credentials
- `403 Forbidden` – Blocked user or restricted action
- `404 Not Found` – User does not exist
- `409 Conflict` – Duplicate username during registration

---

## 🗄 Database Design

### `users` Table

- id (Primary Key)
- username (Unique)
- password
- role (USER / ADMIN)
- status (ACTIVE / BLOCK)
- is_deleted (Soft delete flag)
- created_at
- updated_at

---

## 🚧 Future Improvements

- Password hashing using BCrypt
- Spring Security integration
- Role-based endpoint protection
- JWT authentication
- Pagination & sorting for user listing
- Global API response wrapper
- API documentation using Swagger

---

## 🎯 Learning Objectives

This project focuses on:

- REST API design principles
- Layered architecture implementation
- Exception handling strategy
- DTO pattern usage
- Soft delete implementation
- Role-based logic separation

---

## 📬 Author

Developed as a backend practice project to strengthen understanding of Spring Boot, REST APIs, and database interaction using JdbcTemplate.
