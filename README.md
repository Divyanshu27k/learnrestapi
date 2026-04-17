# REST API Development with Java & Spring Boot

This repository serves as a comprehensive learning journey into building enterprise-grade RESTful services.
It covers everything from basic CRUD operations to advanced topics like JWT security, multi-tenancy, and JPA relationships.

---

## 🚀 Key Features

* **RESTful Architecture**
  Implementation of standard HTTP methods: GET, POST, PUT, DELETE

* **Spring Security & JWT**
  Stateless authentication with role-based access control (RBAC)

* **Database Persistence**
  Using Spring Data JPA with MySQL/PostgreSQL for complex data mapping

* **Validation**
  DTO-based validation using `@Valid` and custom validators

* **Exception Handling**
  Centralized global exception handling using `@ControllerAdvice`

* **API Documentation**
  Swagger / OpenAPI integration for interactive API testing

---

## 🛠️ Tech Stack

* **Language:** Java 17+
* **Framework:** Spring Boot 3.x
* **Build Tool:** Maven
* **IDE:** NetBeans / IntelliJ IDEA
* **Database:** MySQL / PostgreSQL
* **Tools:** Postman, Git

---

## 🏗️ Project Structure

The project follows a layered architecture for scalability and maintainability:

* **Controller Layer**
  Handles HTTP requests and maps them to services

* **Service Layer**
  Contains business logic

* **Repository Layer**
  Handles database operations using Spring Data JPA

* **Entity Layer**
  Represents database schema

* **DTO Layer**
  Separates API response from internal structure

---

## 🚦 Getting Started

### Prerequisites

* JDK 17 or higher
* MySQL Server
* Maven installed

---

### Installation

#### 1. Clone the Repository

```bash
git clone https://github.com/your-username/learning-rest-api.git
cd learning-rest-api
```

#### 2. Configure Database

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/demo_db
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

#### 3. Run the Application

```bash
mvn spring-boot:run
```

---

## 🧪 API Endpoints (Example)

| Method | Endpoint           | Description       |
| ------ | ------------------ | ----------------- |
| GET    | /api/v1/items      | Fetch all items   |
| POST   | /api/v1/items      | Create a new item |
| GET    | /api/v1/items/{id} | Get item by ID    |
| PUT    | /api/v1/items/{id} | Update item       |
| DELETE | /api/v1/items/{id} | Delete item       |

---

## 📈 Learning Objectives

* [x] Setup Spring Boot project
* [x] Implement CRUD APIs
* [x] JPA Entity Relationships (@OneToMany, @ManyToMany)
* [x] JWT Authentication & Security
* [x] Third-party API Integration (GSTIN, Payment Gateway)
* [x] Docker Deployment

---

## 📝 License

Distributed under the MIT License. See `LICENSE` for more information.

---

## 🚀 GitHub Upload Instructions

```bash
git add README.md
git commit -m "docs: add comprehensive README for REST API learning"
git push origin main
```
