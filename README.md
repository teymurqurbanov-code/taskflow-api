# TaskFlow API

A RESTful Task Management API built with Java and Spring Boot.

TaskFlow API provides endpoints for creating, retrieving, updating, and deleting tasks. It also supports task status and priority management, request validation, and centralized exception handling.

## Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Web
- MySQL
- Maven
- Hibernate
- JUnit 5
- Mockito

## Features

- Create a new task
- Retrieve all tasks
- Retrieve a task by ID
- Update an existing task
- Delete a task
- Task status management
- Task priority management
- Request validation
- Global exception handling

## Installation & Setup

### 1. Clone the repository

```bash
git clone https://github.com/teymurqurbanov-code/taskflow-api.git
```

### 2. Configure the database

Create a MySQL database named:

```sql
CREATE DATABASE taskflow;
```

Configure the following environment variables before running the application:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

### 3. Run the application

Using Maven Wrapper:

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get a task by ID |
| POST | `/api/tasks` | Create a new task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Error Handling

The application uses centralized exception handling to provide consistent error responses.

## Validation

Incoming requests are validated to ensure data integrity.