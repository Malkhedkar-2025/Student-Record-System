# Full Stack Todo App

A complete todo application built with React (frontend), Java Spring Boot (backend), and MongoDB (database).

## Features
- Add new tasks with title and description
- View all tasks from the database
- Delete tasks
- Real-time updates between frontend and backend

## Project Structure
```
intern2/
├── backend/                 # Java Spring Boot API
│   ├── pom.xml
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/todoapp/
│   │       │   ├── TodoAppApplication.java
│   │       │   ├── controller/
│   │       │   │   └── TaskController.java
│   │       │   ├── model/
│   │       │   │   └── Task.java
│   │       │   ├── repository/
│   │       │   │   └── TaskRepository.java
│   │       │   └── service/
│   │       │       └── TaskService.java
│   │       └── resources/
│   │           └── application.properties
├── frontend/               # React Application
│   ├── package.json
│   ├── public/
│   │   └── index.html
│   └── src/
│       ├── App.js
│       ├── App.css
│       ├── index.js
│       ├── index.css
│       └── services/
│           └── TaskService.js
└── README.md
```

## Prerequisites
- Java 17 or higher
- Maven
- Node.js and npm
- MongoDB (running on localhost:27017)

## Setup Instructions

### 1. Setup MongoDB
Make sure MongoDB is running on your system:
```bash
# Start MongoDB service
mongod
```

### 2. Run Backend
Navigate to the backend directory:
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
The backend will start on `http://localhost:8080`

### 3. Run Frontend
Navigate to the frontend directory:
```bash
cd frontend
npm install
npm start
```
The frontend will start on `http://localhost:3000`

## API Endpoints

### Tasks API
- `GET /api/tasks` - Get all tasks
- `POST /api/tasks` - Create a new task
- `DELETE /api/tasks/{id}` - Delete a task by ID

### Request/Response Format

#### Create Task (POST)
```json
{
  "title": "Task title",
  "description": "Task description (optional)"
}
```

#### Task Response
```json
{
  "id": "task-id",
  "title": "Task title",
  "description": "Task description",
  "completed": false,
  "createdAt": "2023-12-01T10:30:00",
  "updatedAt": "2023-12-01T10:30:00"
}
```

## Usage
1. Open your browser and go to `http://localhost:3000`
2. Add a new task using the form
3. View all tasks in the list
4. Delete tasks using the delete button

## Technologies Used
- **Frontend**: React 18, Axios, CSS3
- **Backend**: Java 17, Spring Boot 3.2.0, Spring Data MongoDB
- **Database**: MongoDB
- **Build Tools**: Maven (backend), npm (frontend)
