![Java](https://img.shields.io/badge/Java-21-orange)

![Spring Boot](https://img.shields.io/badge/SpringBoot-3.3-green)

![Docker](https://img.shields.io/badge/Docker-Enabled-blue)

![GitHub Actions](https://img.shields.io/github/actions/workflow/status/Agentz47/spring-boot-learning/build.yml)

![License](https://img.shields.io/badge/License-MIT-yellow)

# 🎓 Student Management API

A production-ready RESTful API built using **Spring Boot 3**.

This project demonstrates modern backend development practices including authentication, authorization, Docker, CI/CD, automated testing, and cloud deployment.

---

# 🚀 Live Demo

### API

https://spring-boot-learning-production.up.railway.app

### Swagger UI

https://spring-boot-learning-production.up.railway.app/swagger-ui/index.html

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

Hosted on Railway.

Swagger:

https://spring-boot-learning-production.up.railway.app/swagger-ui/index.html

---

## 🏗 Architecture Diagram

The application follows a layered architecture with Spring Boot best practices.

![Architecture](images/architecture.png.png)

---

# 🗄 Database Design

![Database](images/database.png)

---
## Screenshots
![Swagger Home](images/swagger-home.png)

![Swagger Auth](images/swagger-auth.png)

![Docker](images/docker-running.png)

![Docker](images/docker-desktop.png)

![Postman](images/postman-register.png)

![Postman](images/postman-login.png)

![Controller](images/student-api.png)

![Github Actions](images/github-actions.png)

![Railway](images/railway-deployment.png)

---
````
                        Browser / Postman
                                │
                                ▼
                        Spring Boot API
                                │
                                ▼
                        Spring Security
                                │
                                ▼
                            JWT Filter
                                │
                                ▼
                            Controller
                                │
                                ▼
                            Service
                                │
                                ▼
                            Repository
                                │
                                ▼
                              MySQL
````
---

# 👨‍💻 Author

**Sajidh Yazeen**

Bachelor of Computer Science (Software Engineering)