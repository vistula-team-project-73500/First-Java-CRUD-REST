# FitTrack Lite REST

Student ID: 73500

## Project Overview

This project extends the original FitTrack Lite Java CRUD application with a REST API built using Spring Boot. The application manages workout exercises (an equivalent entity to customers) and provides both a graphical web interface and REST endpoints operating on the same application data.

## Repository Structure

- `fittrack-lite/` - Spring Boot application source code
- `doc/` - screenshots/documentation evidence

## How to Run

### Prerequisites

- Java 21
- Maven (or use the included Maven Wrapper)

### Run the application

From the `fittrack-lite` directory:

```bash
cd fittrack-lite
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
cd fittrack-lite
.\mvnw.cmd spring-boot:run
```

The application starts at `http://localhost:8080`.

- GUI: `http://localhost:8080/`
- H2 Console: `http://localhost:8080/h2-console`
- REST API base: `http://localhost:8080/api/exercises`

## API Endpoints

| HTTP method | Endpoint | Description | Status codes |
|-------------|----------|-------------|--------------|
| GET | `/api/exercises` | Return all exercises | 200 |
| GET | `/api/exercises/{id}` | Return an exercise by ID | 200, 404 |
| POST | `/api/exercises` | Create an exercise | 201, 400 |
| PUT | `/api/exercises/{id}` | Update an exercise | 200, 400, 404 |
| DELETE | `/api/exercises/{id}` | Delete an exercise | 204, 404 |
| GET | `/api/exercises?name=Press` | Filter exercises by name | 200 |
| GET | `/api/info` | Return application info | 200 |
| GET | `/api/exercises/statistics` | Return exercise statistics | 200 |

## Example API Requests

### Get all exercises

```bash
curl http://localhost:8080/api/exercises
```

### Get exercise by ID

```bash
curl http://localhost:8080/api/exercises/1
```

### Create an exercise

```bash
curl -X POST http://localhost:8080/api/exercises \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Bench Press\",\"weightKg\":60,\"sets\":3,\"reps\":10}"
```

### Update an exercise

```bash
curl -X PUT http://localhost:8080/api/exercises/1 \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Bench Press\",\"weightKg\":65,\"sets\":4,\"reps\":8}"
```

### Delete an exercise

```bash
curl -X DELETE http://localhost:8080/api/exercises/1
```

### Filter exercises by name

```bash
curl "http://localhost:8080/api/exercises?name=Press"
```

### Get application info

```bash
curl http://localhost:8080/api/info
```

### Get statistics

```bash
curl http://localhost:8080/api/exercises/statistics
```

## Error Responses

- `400 Bad Request` - invalid input data (e.g., missing name, invalid sets/reps/weight).
- `404 Not Found` - requesting/updating/deleting an exercise ID that does not exist.

## Screenshots

Screenshots demonstrating the application and API tests placed in the `doc/` directory, including:

- application running locally,
- successful GET, POST, PUT, DELETE requests,
- filtering exercises by name,
- an appropriate error response,
- statistics endpoint working correctly.

## Collaboration Pull Requests

- [My Pull Request to partner's repository](https://github.com/72786-Rudzenia/First-Java-CRUD-REST/pull/3)
- [Partner's Pull Request to my repository](https://github.com/vistula-team-project-73500/First-Java-CRUD-REST/pull/1)
