# Coupon Management System - Backend

## 📝 Overview
A robust and scalable **RESTful API** for a Coupon Management System. This system allows administrators to manage companies and customers, while providing a secure platform for companies to issue coupons and customers to purchase them.

The project demonstrates advanced backend capabilities, including secure authentication, database persistence, and a clean architectural design.

## 🚀 Technologies Used
* **Java 17 (LTS)**
* **Spring Boot 3.4.x**
* **Spring Security** with **JWT** (JSON Web Tokens)
* **Spring Data JPA** (Hibernate)
* **MySQL Database**
* **SpringDoc OpenAPI** (Swagger UI)
* **Maven** for Dependency Management

## 🛠️ Key Features
* **Authentication & Authorization:** Secure login system using JWT. Role-based access control (Admin, Company, Customer).
* **Admin Module:** Complete CRUD operations for managing Companies and Customers.
* **Global Exception Handling:** Centralized error management using `@ControllerAdvice` for clean and consistent API responses.
* **Interactive Documentation:** Integrated Swagger UI to test and explore all API endpoints.
* **REST Principles:** Strict adherence to RESTful standards (correct HTTP methods, status codes, and resource naming).

## 📂 Project Structure
```plaintext
src/main/java/com/israela/coupons/
├── Controller/    # REST Endpoints
├── Service/       # Business Logic
├── Repository/    # Data Access Layer (JPA)
├── Entities/      # Database Models
├── Security/      # JWT & Security Configuration
└── Exception/     # Global Error Handling
```
🚥 Getting Started
Prerequisites
JDK 17 or higher

MySQL Server

Maven

Installation
Clone the repository:

Bash

git clone [https://github.com/yael-Gan/coupon-system-backend.git](https://github.com/yael-Gan/coupon-system-backend.git)
Configure your database in src/main/resources/application.properties:

Properties

spring.datasource.url=jdbc:mysql://localhost:3306/coupon_db
spring.datasource.username=your_username
spring.datasource.password=your_password
Run the application:

Bash

mvn spring-boot:run
📖 API Documentation
Once the server is running, you can access the interactive Swagger documentation at:

http://localhost:8080/swagger-ui/index.html