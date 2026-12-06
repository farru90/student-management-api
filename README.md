# Student Management REST API

A production-structured RESTful backend service built with **Java**, **Spring Boot 3**, **Spring Data JPA**, **Bean Validation**, **MySQL / H2**, and **JUnit 5**.

Built as a modern Spring Boot backend architecture featuring layered Controller → Service → Repository separation, DTO isolation, global exception handling, pagination, and Docker support for Render deployment.

## Key Features

- **Layered Architecture:** Clean separation between `Controller`, `Service`, `Repository`, `Entity`, and `DTO` records.
- **CRUD + Search & Pagination:** Filter students by `course` or keyword `search` (`fullName`/`email`) with Spring `Pageable` support.
- **Validation & Consistent Error Responses:** Jakarta Bean Validation (`@Valid`) and `@RestControllerAdvice` returning structured HTTP `400`, `404`, and `409` JSON error payloads.
- **Dual Database Profiles:** Zero-setup H2 (MySQL compatibility mode) by default, plus production-ready `mysql` profile via environment variables.
- **Integration Tested:** Full lifecycle `MockMvc` tests covering CRUD, duplicate email conflict, pagination/filtering, validation errors, and 404 handling.
- **Deployment Ready:** Multi-stage `Dockerfile` ready for Render or Railway.

## Tech Stack

- Java 21 (bytecode target) / Spring Boot 3.5.x
- Spring Web, Spring Data JPA (Hibernate), Bean Validation, Actuator
- MySQL Connector/J & H2 Database
- JUnit 5 & MockMvc
- Maven & Docker

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/students` | Create a new student record (`201 Created`) |
| `GET` | `/api/v1/students` | Paginated list (`?page=0&size=10&course=...&search=...`) |
| `GET` | `/api/v1/students/{id}` | Fetch student by ID (`404` if missing) |
| `PUT` | `/api/v1/students/{id}` | Update student details |
| `DELETE` | `/api/v1/students/{id}` | Delete student record (`204 No Content`) |
| `GET` | `/actuator/health` | Service health check |

## Run Locally

```bash
# 1. Run integration tests
mvn test

# 2. Start API locally (H2 in-memory MySQL-mode DB)
mvn spring-boot:run

# 3. Run with MySQL profile
DB_URL=jdbc:mysql://localhost:3306/student_management DB_USER=root DB_PASS=yourpass \
  mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=mysql"
```

### Example `curl` Request

```bash
curl -X POST http://localhost:8080/api/v1/students \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Khan Farhaan",
    "email": "farhaan@example.com",
    "course": "B.Sc IT",
    "graduationYear": 2023,
    "cgpa": 7.44
  }'
```
