# School Management System

Spring Boot REST API for school management with Student and Teacher modules, PostgreSQL, Swagger, and JPA.

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.2**
- **Spring Data JPA** – Database access
- **Spring Security** – API security (configured for development)
- **Spring Validation** – Request validation
- **PostgreSQL** – Database
- **SpringDoc OpenAPI** – Swagger UI for API documentation

## Features

- **Student Management** – CRUD operations, search by name/email
- **Teacher Management** – CRUD operations, filter by subject, experience, responsibilities
- **Data Seeders** – Auto-populate sample data on first run (100+ students, 100 teachers)
- **CORS** – Configured for Angular frontend (`http://localhost:4200`)
- **API Documentation** – Interactive Swagger UI

## Prerequisites

- Java 17+
- PostgreSQL
- Gradle (or use included wrapper)

## Setup

### 1. Database

Create a PostgreSQL database:

```sql
CREATE DATABASE school_management;
```

### 2. Configuration

Set the database password (optional – defaults to `password`):

```bash
# Windows PowerShell
$env:DB_PASSWORD="your_password"

# Or add to application.properties (not recommended for production)
```

### 3. Run the Application

```bash
# Using Gradle wrapper
./gradlew bootRun          # Linux/Mac
gradlew.bat bootRun        # Windows

# Or build and run the JAR
./gradlew bootJar
java -jar build/libs/school-management-0.0.1-SNAPSHOT.jar
```

## API Endpoints

| Base URL | Description |
|----------|-------------|
| `http://localhost:8080` | Application root |
| `http://localhost:8080/api/students` | Student CRUD & search |
| `http://localhost:8080/api/teachers` | Teacher CRUD & search |
| `http://localhost:8080/swagger-ui/index.html` | Swagger UI |
| `http://localhost:8080/v3/api-docs` | OpenAPI JSON |

### Student Endpoints

- `GET /api/students` – List all students
- `GET /api/students/{id}` – Get student by ID
- `GET /api/students/search?firstName=&lastName=` – Search by name
- `GET /api/students/email/{email}` – Get by email
- `POST /api/students` – Create student
- `PUT /api/students/{id}` – Update student
- `DELETE /api/students/{id}` – Delete student

### Teacher Endpoints

- `GET /api/teachers` – List all teachers
- `GET /api/teachers/{id}` – Get teacher by ID
- `GET /api/teachers/subject/{subject}` – Filter by subject (e.g. MATH, SCIENCE)
- `GET /api/teachers/experience/{years}` – Filter by min years of experience
- `GET /api/teachers/responsibility/{responsibility}` – Filter by additional responsibility
- `POST /api/teachers` – Create teacher
- `PUT /api/teachers/{id}` – Update teacher
- `DELETE /api/teachers/{id}` – Delete teacher

## Project Structure

```
school-management/
├── src/main/java/com/school/school_management/
│   ├── config/          # Security, CORS, Swagger
│   ├── controller/      # REST controllers
│   ├── data/            # Data seeders
│   ├── entity/          # JPA entities
│   ├── model/           # Enums (Subject, AdditionalResponsibilities)
│   ├── repository/      # Spring Data repositories
│   └── service/         # Business logic
├── src/main/resources/
│   └── application.properties
└── build.gradle
```

## License

Apache 2.0
