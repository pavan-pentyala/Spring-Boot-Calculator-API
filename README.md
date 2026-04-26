# Spring Boot Calculator API Learning Project

## 1. Project Title and One-Line Description
Spring Boot Calculator API Learning Project is a small Spring Boot learning project that exposes basic REST endpoints for arithmetic operations, app info, and a sample user list using an H2 in-memory database.

## 2. Why I Built This
I built this while learning the basics of Spring Boot and REST API development. The project started as small lab-style exercises around AOP, JDBC, H2, and controller/service/repository structure, then ended up as one combined mini project.

## 3. Tech Stack
- Spring Boot: Used to build and run the REST application with minimal setup.
- Spring Web: Used to create HTTP endpoints and return JSON responses.
- Spring AOP: Used to log execution time around service methods.
- Spring DevTools: Used for faster restart during local development.
- Spring JDBC: Used to access the database with `JdbcTemplate`.
- H2 in-memory database: Used for temporary local data storage without external DB setup.
- Postman: Used to manually test the API endpoints.
- Maven: Used to build and run the project.
- Java 21: Required by the Maven build configuration.

## 4. Features
- `GET /users` returns a small hardcoded list of sample users.
- `GET /info` returns the configured Spring application name.
- `GET /calculate/add?a=5&b=2` performs addition.
- `GET /calculate/subtract?a=5&b=2` performs subtraction.
- `GET /calculate/multiply?a=5&b=2` performs multiplication.
- `GET /calculate/divide?a=5&b=2` performs division.
- `GET /calculate/history` returns calculation history saved in H2 for the current app session.
- Invalid non-numeric query parameters return a simple error response.
- Division by zero returns a simple error response instead of saving a record.

## 5. What I Learned
- Used constructor-based dependency injection with `@Qualifier` to select different arithmetic service beans.
- Wrote an `@Around` aspect to measure and log method execution time.
- Used `JdbcTemplate` with a custom `RowMapper` instead of an ORM to read and write calculation records.
- Initialized an H2 in-memory database with `schema.sql` and accessed it through Spring Boot datasource configuration.
- Handled invalid request parameter types with `@ExceptionHandler(MethodArgumentTypeMismatchException.class)`.

## 6. How to Run It
Prerequisites:
- Java 21
- Maven, or use the included Maven wrapper
- Git

Clone the project:
```powershell
git clone https://github.com/pavan-pentyala/Spring-Boot-Calculator-API.git
cd Spring-Boot-Calculator-API
```

Configuration:
```text
No environment variables are required.
The app uses an H2 in-memory database configured in src/main/resources/application.properties.
It starts on port 8081 by default.
```

Run the application:
```powershell
.\mvnw.cmd spring-boot:run
```

Run tests:
```powershell
.\mvnw.cmd test
```

Access the app:
```text
Base URL: http://localhost:8081
H2 Console: http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:calcdb
Username: sa
Password: leave blank
```

## 7. Known Limitations
- The user list is hardcoded. There is no create, update, or delete flow.
- Data is stored in an in-memory H2 database, so calculation history is lost when the app stops.
- The API uses only simple GET endpoints and does not include request validation, DTO separation, or authentication.
- Error handling is basic and local to the calculator controller. There is no shared `@ControllerAdvice`.
- Test coverage is minimal right now. The project only has a context load test.

## 8. Course Context
Built as part of Rest API Development Using Spring during MTech in M.Tech at SRMIST.
