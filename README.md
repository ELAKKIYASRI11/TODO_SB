# Todo List App

A todo list built with Spring Boot, Spring Data JPA and MySQL, with a web front end in plain HTML, CSS and JavaScript.

## Features

- Add, view, edit and delete tasks
- Mark tasks as done or open
- Filter by All, Open or Done

## Tech stack

Java 17, Spring Boot 3.3.5, Spring Data JPA (Hibernate), MySQL, Maven

## Run locally

You need JDK 17 or later, Maven (or IntelliJ IDEA) and MySQL.

1. Clone the repository:

   ```bash
   git clone https://github.com/ELAKKIYASRI11/TODO_SB.git
   cd TODO_SB
   ```

2. Create the database:

   ```sql
   CREATE DATABASE alert_db;
   ```

3. In `src/main/resources/application.properties`, check the MySQL username (default `root`). The password setting uses a placeholder, so set the environment variable it names to your MySQL password.

4. Run `mvn spring-boot:run`, or run `App.java` in IntelliJ.

5. Open http://localhost:8080

## API

| Method | Endpoint | Description | Body |
|---|---|---|---|
| POST | `/post` | Add a task | Task JSON |
| GET | `/getAll` | List all tasks | |
| GET | `/get/{id}` | Get one task | |
| PUT | `/put/{id}` | Update a task | Task JSON |
| PATCH | `/patch/{id}` | Set completion | `true` or `false` |
| DELETE | `/delete/{id}` | Delete a task | |

Example task:

```json
{
  "name": "Asha",
  "task": "Study JPA",
  "description": "Revise entity mappings",
  "completion": false
}
```
## Project structure

```
TODO_SB/
├── pom.xml                        Maven dependencies and build
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/org/example/
    │   │   ├── App.java             Entry point
    │   │   ├── Task.java            Entity (table: alert)
    │   │   ├── TaskRepository.java  Data access
    │   │   ├── TaskService.java     Business logic
    │   │   └── TaskController.java  REST endpoints
    │   └── resources/
    │       ├── application.properties  Database settings
    │       ├── Springconfig.xml        Spring XML configuration
    │       └── static/index.html       Front end
    └── test/java/org/example/
        └── AppTest.java             Tests
```

## Screenshots

<img width="437" height="316" alt="Todo app screenshot" src="https://github.com/user-attachments/assets/552083da-e1cd-45b3-a16d-3be294102dbe" />
<img width="437" height="316" alt="Todo app screenshot" src="https://github.com/user-attachments/assets/8fcd64b1-9c22-42ec-8c7d-b6089d1f2d1d" />
