# ✅ Task Manager REST API

A RESTful backend API for task management built with Spring Boot and MySQL.

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA, Hibernate, MySQL, Lombok
- **Tools:** Postman, Maven, IntelliJ IDEA

## ✨ Features
- Create, Read, Update, Delete tasks
- Task status lifecycle — PENDING → IN_PROGRESS → COMPLETED
- Clean 3-layer architecture
- Auto schema creation with JPA
- Tested with Postman

## 📁 Project Structure
```
src/
├── controller/   → TaskController.java
├── service/      → TaskService.java
├── repository/   → TaskRepository.java
├── entity/       → Task.java
└── resources/    → application.properties
```

## 🚀 How to Run

```bash
# 1. Create MySQL database
CREATE DATABASE taskdb;

# 2. Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

# 3. Run Spring Boot app
# Runs on http://localhost:8080
```

## 🔗 API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/tasks | Get all tasks |
| GET | /api/tasks/{id} | Get task by ID |
| POST | /api/tasks | Create new task |
| PUT | /api/tasks/{id} | Update task |
| DELETE | /api/tasks/{id} | Delete task |

## 📋 Task Model
```json
{
  "id": 1,
  "title": "Complete project",
  "description": "Finish the Spring Boot project",
  "status": "PENDING"
}
```

## 📊 Task Status Flow
```
PENDING → IN_PROGRESS → COMPLETED
```
