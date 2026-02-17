# Task Manager API

REST API for task management built with Spring Boot, following best practices such as layered architecture, DTO pattern, filtering, pagination, sorting, validation, and global exception handling.

This project was created as part of my studies in Back-End development with Java and Spring.

---

## Technologies

- Java 25
- Spring Boot 4.0.2
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- Flyway (database migrations)
- Maven

---

## Architecture

The project follows a layered architecture pattern:

Controller → Service → Repository → Database

It also includes:

* **DTO Pattern:** Used for request and response data to decouple the API contract from the persistence layer.
* **Specification Pattern:** Dynamic filtering of tasks.
* **Pagination & Sorting:** Implemented using Pageable.
* **Custom Sorting:** Enum-based sorting for priority and status.
* **Centralized Exception Handling:** Implemented with `@RestControllerAdvice` to provide consistent error responses.
* **Data Validation:** Input validation using Jakarta Bean Validation.
* **Database Versioning:** Managed with Flyway to ensure schema consistency across environments.

---

## Database

This project uses PostgreSQL and Flyway for database migrations.

Database schema is managed through Flyway migrations and executed automatically when the application starts.

---

## Endpoints

| Method   | Endpoint          | Description             | Success Status   |
|:---------|:------------------|:------------------------|:-----------------|
| `POST`   | `/api/tasks`      | Create a new task       | `201 Created`    |
| `GET`    | `/api/tasks`      | List all tasks          | `200 OK`         |
| `PATCH`  | `/api/tasks/{id}` | Update an existing task | `200 OK`         |
| `DELETE` | `/api/tasks/{id}` | Remove a task           | `204 No Content` |

### Request Body Example (POST)
```json
{
  "title": "Study Spring Boot",
  "description": "Fazer o trabalho",
  "dueDate": "2026-02-20",
  "priority": "HIGH"
}
```
Fields **description** and **dueDate** are optional.

### Request Body Example (PATCH)
```json
{
  "status": "IN_PROGRESS"
}
```

---

## Filtering

| Parameter  | Description                 |
|:-----------|:----------------------------|
| title      | Filter by title (contains)  |
| dueDate    | Filter by due date          |
| status     | Filter by task status       |
| priority   | Filter by task priority     |

Example:

```
GET /api/tasks?status=todo&priority=high
```
Enum filters are case-insensitive.

---

## Sorting

Supported fields:

* title

* dueDate

* createdAt

* status (custom order)

* priority (custom order)

Example:

```
GET /api/tasks?sort=priority,desc
GET /api/tasks?sort=status,asc
GET /api/tasks?sort=priority,desc&sort=createdAt,asc
```

Custom priority order:

```
LOW → MEDIUM → HIGH
```

Custom status order:

```
CANCELED → TODO → IN_PROGRESS → DONE
```

---

## Error handling

All errors follow a consistent structure:

```json
{
  "timestamp": "2026-02-17T17:34:50Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation error",
  "path": "/api/tasks",
  "errors": {}
}
```

Validation error Example(400 Bad Request):

```json
{
  "message": "Validation error",
  "errors": {
    "title": "must not be blank"
  }
}
```

Invalid enum value Example(400 Bad Request):

```json
{
  "message": "Validation error",
  "errors": {
    "priority": "Invalid value 'test'. Allowed values: LOW, MEDIUM, HIGH"
  }
}
```

Resource not found Example(404 Not Found):

```json
{
  "message": "Task with id 1 not found",
  "errors": {}
}
```

Internal server error (500):

```json
{
  "message": "Internal server error",
  "errors": {}
}
```

---

## Running the project

### Requirements

- Java 25
- Maven
- PostgreSQL

---

### 1. Clone the repository

```bash
git clone https://github.com/lucianoomayer/task-manager-api.git
```

---

### 2. Configure the database

Create a PostgreSQL database, for example:

taskdb

Then configure application.properties:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/taskdb
spring.datasource.username=postgres
spring.datasource.password=postgres
```

---

### 3. Run the application

```bash
mvn spring-boot:run
```

The API will be available at:

http://localhost:8080/api/tasks
