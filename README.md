# First Java CRUD REST

**Student ID:** 72786

## Project Overview
This project is a Java CRUD REST API application built with Spring Boot. The application manages customer records and provides both a web interface / H2 database console and REST endpoints operating on the same application data.

## Repository Structure
- `src/` — Spring Boot application source code
- `pom.xml` — Maven project configuration and dependencies
- `doc/` — screenshots and documentation evidence

## How to Run

### Prerequisites
- Java 21+ (tested with Java 27)
- Maven (or use the included Maven Wrapper)

### Run the application
From the root directory of the repository:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts at `http://localhost:8080`.
- **Web / GUI:** `http://localhost:8080/`
- **H2 Console:** `http://localhost:8080/h2-console`
- **REST API base:** `http://localhost:8080/api/customers`

## API Endpoints

| HTTP method | Endpoint | Description | Status codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/customers` | Return all customers | `200` |
| `GET` | `/api/customers/{id}` | Return a customer by ID | `200`, `404` |
| `POST` | `/api/customers` | Create a new customer | `201`, `400` |
| `PUT` | `/api/customers/{id}` | Update an existing customer | `200`, `400`, `404` |
| `DELETE` | `/api/customers/{id}` | Delete a customer | `204`, `404` |
| `GET` | `/api/info` | Return application info | `200` |
| `GET` | `/api/customers/statistics` | Return customer statistics | `200` |

## Example API Requests

### Get all customers
```bash
curl http://localhost:8080/api/customers
```

### Get customer by ID
```bash
curl http://localhost:8080/api/customers/4
```

### Create a customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john.doe@example.com\"}"
```

### Update a customer
```bash
curl -X PUT http://localhost:8080/api/customers/4 \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"John\",\"lastName\":\"Updated\",\"email\":\"john.updated@example.com\"}"
```

### Delete a customer
```bash
curl -X DELETE http://localhost:8080/api/customers/4
```

### Get application info
```bash
curl http://localhost:8080/api/info
```

### Get statistics
```bash
curl http://localhost:8080/api/customers/statistics
```

## Error Responses
- **400 Bad Request** — invalid input data (e.g., missing required fields or invalid values).
- **404 Not Found** — requesting, updating, or deleting a customer ID that does not exist (for example, `GET /api/customers/9999`).

## Screenshots
Screenshots demonstrating the application and API tests placed in the `doc/` directory, including:
- application running locally,
- successful `POST`, `GET`, `PUT`, and `DELETE` requests,
- `GET /api/info` endpoint response,
- error response (`404 Not Found` for a non-existent customer ID),
- statistics endpoint working correctly.

## Collaboration Pull Requests
- **My Pull Request to partner's repository:** https://github.com/vistula-team-project-73500/First-Java-CRUD-REST/pull/1
- **Partner's Pull Request to my repository:** https://github.com/72786-Rudzenia/First-Java-CRUD-REST/pull/3
