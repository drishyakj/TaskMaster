# TaskMaster


TaskMaster is a backend REST API designed for task tracking and team collaboration, built using Spring Boot and MySQL. The project was developed with the assistance of AI agents to accelerate development and implementation.

---

## Features

- **User Auth** – Register, login (JWT token), view and update profile
- **Task Management** – Create, read, update, delete tasks with title, description, due date, status, priority
- **Task Assignment** – Assign tasks to team members
- **Filtering & Search** – Filter tasks by status, search by keyword
- **Teams** – Create teams, join teams, manage members
- **Comments** – Add and view comments on tasks
- **Attachments** – Upload and download files attached to tasks

---

## Tech Stack

| Layer       | Technology         |
|-------------|--------------------|
| Language    | Java 17            |
| Framework   | Spring Boot 3.2    |
| Database    | MySQL              |
| ORM         | Spring Data JPA    |
| Auth        | JWT (jjwt 0.11.5)  |
| Security    | Spring Security    |
| Build Tool  | Maven              |

---

## Project Structure

```
src/main/java/com/taskmaster/
├── TaskMasterApplication.java      # Entry point
├── config/
│   └── SecurityConfig.java         # Spring Security + JWT filter setup
├── controller/
│   ├── AuthController.java         # Register, login, profile
│   ├── TaskController.java         # Task CRUD, filter, search
│   ├── TeamController.java         # Team management
│   ├── CommentController.java      # Task comments
│   └── AttachmentController.java   # File uploads/downloads
├── dto/                            # Request/response data classes
├── exception/
│   └── GlobalExceptionHandler.java # Handles errors globally
├── model/                          # JPA entities (User, Task, Team, Comment, Attachment)
├── repository/                     # Spring Data JPA repositories
├── security/                       # JWT logic + UserDetailsService
└── service/                        # Business logic
```

---

## Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL

### Database Setup

```sql
CREATE DATABASE taskmaster_db;
```

### Configuration

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmaster_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Run the App

```bash
git clone https://github.com/your-username/TaskMaster.git
cd TaskMaster
mvn spring-boot:run
```

The server starts at `http://localhost:8080`

---

## API Endpoints

### Auth

| Method | Endpoint             | Description              | Auth Required |
|--------|----------------------|--------------------------|---------------|
| POST   | `/api/auth/register` | Register a new user      | No            |
| POST   | `/api/auth/login`    | Login, returns JWT token | No            |
| GET    | `/api/auth/profile`  | Get current user profile | Yes           |
| PUT    | `/api/auth/profile`  | Update profile           | Yes           |

### Tasks

| Method | Endpoint           | Description                   | Auth Required |
|--------|--------------------|-------------------------------|---------------|
| POST   | `/api/tasks`       | Create a task                 | Yes           |
| GET    | `/api/tasks`       | Get all tasks (filter/search) | Yes           |
| GET    | `/api/tasks/my`    | Tasks assigned to me          | Yes           |
| GET    | `/api/tasks/{id}`  | Get task by ID                | Yes           |
| PUT    | `/api/tasks/{id}`  | Update a task                 | Yes           |
| DELETE | `/api/tasks/{id}`  | Delete a task                 | Yes           |

Query params for `GET /api/tasks`:
- `?status=OPEN` - filter by status (`OPEN`, `IN_PROGRESS`, `COMPLETED`)
- `?search=keyword` - search by title or description

### Teams

| Method | Endpoint               | Description           | Auth Required |
|--------|------------------------|-----------------------|---------------|
| POST   | `/api/teams`           | Create a team         | Yes           |
| GET    | `/api/teams`           | List all teams        | Yes           |
| GET    | `/api/teams/{id}`      | Get team by ID        | Yes           |
| POST   | `/api/teams/{id}/join` | Join a team           | Yes           |

### Comments

| Method | Endpoint                          | Description              |
|--------|-----------------------------------|--------------------------|
| POST   | `/api/tasks/{taskId}/comments`    | Add comment to task      |
| GET    | `/api/tasks/{taskId}/comments`    | Get comments for task    |

### Attachments

| Method | Endpoint                                              | Description              |
|--------|-------------------------------------------------------|--------------------------|
| POST   | `/api/tasks/{taskId}/attachments`                     | Upload file (`multipart/form-data`, field: `file`) |
| GET    | `/api/tasks/{taskId}/attachments`                     | List attachments          |
| GET    | `/api/tasks/{taskId}/attachments/{id}/download`       | Download a file           |

---

## Example Usage

### 1. Register

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"alice","email":"alice@test.com","password":"Pass123!","fullName":"Alice Smith"}'
```

### 2. Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"alice@test.com","password":"Pass123!"}'
```
Copy the `token` from the response.

### 3. Create a Task

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Authorization: Bearer <your_token>" \
  -H "Content-Type: application/json" \
  -d '{"title":"Fix login bug","description":"Users cannot log in","dueDate":"2026-04-01","priority":"HIGH"}'
```

### 4. Get My Tasks

```bash
curl http://localhost:8080/api/tasks/my \
  -H "Authorization: Bearer <your_token>"
```

### 5. Filter by Status

```bash
curl "http://localhost:8080/api/tasks?status=OPEN" \
  -H "Authorization: Bearer <your_token>"
```

### 6. Add a Comment

```bash
curl -X POST http://localhost:8080/api/tasks/1/comments \
  -H "Authorization: Bearer <your_token>" \
  -H "Content-Type: application/json" \
  -d '{"content":"Working on this now!"}'
```

---

## License

Open-source and free to use.