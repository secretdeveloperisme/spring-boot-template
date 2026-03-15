# Spring Boot REST API Template

## Purpose
This project serves as a template for building RESTful APIs using Spring Boot. It provides a solid foundation with essential features like security, database migrations, API documentation, and centralized exception handling pre-configured, allowing developers to focus immediately on business logic.

## Application Domain
As a sample business use case built into this template, it includes a complete CRUD application for managing an English vocabulary. 

**Features included:**
- Create, Read, Update, and Delete (CRUD) vocabulary entries.
- Fetch and save new vocabulary words automatically from an external service ([Dictionary API](https://dictionaryapi.dev/)).
- Import and Export vocabulary lists using CSV files.

## Dependencies
This template is built with modernize tooling and libraries:
- **Java 21**
- **Spring Boot 3.4.0**
  - Spring Web (REST APIs)
  - Spring Security (Authentication & Authorization)
  - Spring Data JPA (ORM / Database Access)
  - Spring Boot Actuator (Monitoring)
  - Spring Boot Validation
- **Database & Migrations**
  - PostgreSQL Driver
  - Liquibase (Schema Migrations)
- **Security & Utilities**
  - JSON Web Tokens (JJWT 0.12.6)
  - Apache HttpClient 5 (External HTTP Requests)
  - OpenCSV (CSV Processing)
- **Code Generation & Boilerplate Reduction**
  - Lombok
  - MapStruct (DTO <-> Entity Mapping)
- **API Documentation**
  - Springdoc OpenAPI 3 (Swagger UI)
- **Testing**
  - Spring Boot Starter Test
  - Spring Security Test

## Project Structure
The project follows a standard layered architecture:

```text
spring-boot-template/
└── src/
    ├── main/
    │   ├── java/com/hoanglinh/spring_boot_template/
    │   │   ├── configurations/   # Security, beans, JWT setup
    │   │   ├── constants/        # Global application constants
    │   │   ├── controllers/      # REST API Endpoints
    │   │   ├── dto/              # Data Transfer Objects
    │   │   ├── exceptions/       # Custom exceptions & GlobalExceptionHandler
    │   │   ├── filters/          # Request filters (e.g. JWT Auth Filter)
    │   │   ├── interceptors/     # Web interceptors
    │   │   ├── mappers/          # MapStruct interface mappers
    │   │   ├── models/           # JPA Entities
    │   │   ├── repositories/     # Spring Data JPA Repositories
    │   │   ├── services/         # Business logic layer
    │   │   └── utils/            # Shared utility classes
    │   └── resources/
    │       ├── application.properties          # Base active profile
    │       ├── application-dev.properties      # Dev environment config    
    │       ├── application-prod.properties     # Prod environment config
    │       ├── application-test.properties     # Test environment config
    │       ├── log4j2.xml                      # Logging configuration
    │       └── db/migrations/                  # Liquibase changelogs
    └── test/                                   # Unit and Integration tests
```

## How to Run the Project

### Prerequisites
1. **Java 21** installed.
2. **Maven** installed.
3. **PostgreSQL** installed and running.

### Database Setup
Ensure you have a PostgreSQL database created named `vocabulary_app` (or change the connection string in `src/main/resources/application-dev.properties` to match your local setup).

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vocabulary_app
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### Running the Application

1. **Clone the repository** and navigate to the project root.
2. **Build the project** (this will also generate the MapStruct implementation classes):
   ```bash
   mvn clean install -DskipTests
   ```
3. **Run the Spring Boot application**:
   ```bash
   mvn spring-boot:run
   ```
   *Alternatively, you can run the `SpringBootTemplateApplication` main class directly from your IDE.*

### Accessing the API
Once the application is running, it defaults to port `8080`.
- **API Base URL:** `http://localhost:8080/api/v1`
- **Swagger Documentation:** `http://localhost:8080/swagger-ui.html`
