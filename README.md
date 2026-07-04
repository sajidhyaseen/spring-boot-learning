![Java](https://img.shields.io/badge/Java-21-orange)

![Spring Boot](https://img.shields.io/badge/SpringBoot-3.3-green)

![Docker](https://img.shields.io/badge/Docker-Enabled-blue)

![GitHub Actions](https://img.shields.io/github/actions/workflow/status/Agentz47/spring-boot-learning/build.yml)

![License](https://img.shields.io/badge/License-MIT-yellow)

---
## Table of Contents

## Table of Contents

- [Overview](#-student-management-api)
- [Live Demo](#-live-demo)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Getting Started](#-getting-started)
- [Project Structure](#-project-structure)
- [Authentication](#-authentication)
- [Student API](#-student-api)
- [Docker](#-docker)
- [Deployment](#-deployment)
- [Postman Collection](#-postman-collection)
- [Architecture Diagram](#-architecture-diagram)
- [Database Design](#-database-design)
- [Application Screenshots](#-application-screenshots)
- [Future Improvements](#-future-improvements)
- [Links](#-links)
- [Author](#-author)
---

# 🎓 Student Management API

A production-ready RESTful API built using **Spring Boot 3**.

This project demonstrates modern backend development practices including authentication, authorization, Docker, CI/CD, automated testing, and cloud deployment.

---

# 🚀 Live Demo

### 🌐 Live API
[Live API](https://spring-boot-learning-production.up.railway.app)

### 📖 Swagger UI
[Swagger UI](https://spring-boot-learning-production.up.railway.app/swagger-ui/index.html)

---

# ✨ Features

- JWT Authentication
- Refresh Token Authentication
- Role-based Authorization (ADMIN / USER)
- Student CRUD Operations
- Department Management
- Pagination
- Sorting
- Dynamic Filtering (JPA Specifications)
- Bean Validation
- Global Exception Handling
- Standard API Responses
- Swagger / OpenAPI Documentation
- Docker Support
- Railway Deployment
- GitHub Actions CI

---

# 🛠 Tech Stack

| Category | Technology |
|-----------|------------|
| Language | Java 21 |
| Framework | Spring Boot 3 |
| Security | Spring Security + JWT |
| Database | MySQL |
| ORM | Spring Data JPA + Hibernate |
| Build Tool | Maven |
| API Docs | Swagger / OpenAPI |
| Testing | JUnit 5 + MockMvc |
| Containerization | Docker |
| Cloud | Railway |
| CI | GitHub Actions |

---

# 🚀 Getting Started

Clone the repository

```bash
git clone https://github.com/Agentz47/spring-boot-learning.git
```

Move into the project

```bash
cd spring-boot-learning
```

Run

```bash
docker compose up
```

---

# 📁 Project Structure

```
src/main/java/com/sajidh

├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── security
├── service
└── specification
```

---

# 🔐 Authentication

| Method | Endpoint |
|---------|----------|
| POST | /auth/register |
| POST | /auth/login |
| POST | /auth/refresh-token |

---

# 📚 Student API

| Method | Endpoint |
|---------|----------|
| GET | /students |
| GET | /students/{id} |
| POST | /students |
| PUT | /students/{id} |
| DELETE | /students/{id} |

Supports:

- Pagination
- Sorting
- Filtering

Example:

```
GET /students?page=0&size=10&sortBy=name&direction=asc
```

---

# 🐳 Docker

Build

```bash
docker build -t student-api .
```

Run

```bash
docker compose up
```

---

# ☁ Deployment

The application is containerized using Docker and deployed on Railway. Continuous Integration is handled through GitHub Actions.

Swagger:

https://spring-boot-learning-production.up.railway.app/swagger-ui/index.html

---

# 📬 Postman Collection

A ready-to-use Postman collection is included in this repository.

Location:

postman/Student Management API.postman_collection.json

Import it into Postman to test the API quickly.

---

## 🏗 Architecture Diagram

The application follows a layered architecture with Spring Boot best practices.

![Architecture](images/architecture.png)

---

# 🗄 Database Design

![Database](images/database.png)

---
## 📷 Application Screenshots

### Swagger
![Swagger Home](images/swagger-home.png)

![Swagger Auth](images/swagger-auth.png)

---

### Docker
![Docker](images/docker-running.png)

![Docker](images/docker-desktop.png)

---

### Postman
![Postman](images/postman-register.png)

![Postman](images/postman-login.png)

---

### Controller
![Controller](images/student-api.png)

---

### GitHub
![Github Actions](images/github-actions.png)

---

### Railway
![Railway](images/railway-deployment.png)

---
# 🚀 Future Improvements

- Email verification
- Password reset
- Redis caching
- Unit test coverage >90%
- API versioning
- Monitoring with Prometheus & Grafana
- Kubernetes deployment

---

## 🔗 Links

[Live API](https://spring-boot-learning-production.up.railway.app)

[Swagger UI](https://spring-boot-learning-production.up.railway.app/swagger-ui/index.html)

[GitHub Repository](https://github.com/Agentz47/spring-boot-learning)

---

# 👨‍💻 Author

**Sajidh Yazeen**

Bachelor of Computer Science (Software Engineering)