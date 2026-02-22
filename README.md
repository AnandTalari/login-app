# login-app

A **Spring Boot REST API** that authorizes users based on login credentials. The API exposes a single POST endpoint that validates the provided password and returns **200 OK** when authorized or **401 Unauthorized** when credentials are invalid.

---

## Features

- **REST API** – JSON request/response over HTTP
- **User authorization** – Validates credentials via POST `/api/authorize`
- **Password check** – Authorized when password is `admin135` (any username accepted for this check)
- **Validation** – Request body validated (username and password required)
- **Spring Boot 3.2** – Java 17, embedded Tomcat

---

## Requirements

- **Java 17** or later
- **Maven 3.6+** (or use the Maven Wrapper included in the project if you add it)

---

## Quick Start

### 1. Build the project

```bash
mvn clean package
```

### 2. Run the application

```bash
mvn spring-boot:run
```

Or run the packaged JAR:

```bash
java -jar target/login-app-1.0.0-SNAPSHOT.jar
```

The API will be available at **http://localhost:8080**.

---

## API Reference

### Authorize user

Validates login credentials. Returns **200** if the password is `admin135`, otherwise **401 Unauthorized**.

| Method | Endpoint        | Description        |
|--------|-----------------|--------------------|
| POST   | `/api/authorize` | Authorize a user   |

#### Request

- **Content-Type:** `application/json`
- **Body:**

```json
{
  "username": "your-username",
  "password": "admin135"
}
```

| Field     | Type   | Required | Description  |
|----------|--------|----------|--------------|
| username | string | Yes      | User name    |
| password | string | Yes      | User password (must be `admin135` for success) |

#### Responses

| Status | Description                    | Body          |
|--------|--------------------------------|---------------|
| 200 OK | Authorized                     | `"Authorized"` |
| 401 Unauthorized | Invalid password        | `"Unauthorized"` |
| 400 Bad Request  | Missing/invalid body or validation error | Error details |

#### Example: Authorized (200)

**Request:**

```bash
curl -X POST http://localhost:8080/api/authorize \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin135"}'
```

**Response:** `200 OK` with body `Authorized`

#### Example: Unauthorized (401)

**Request:**

```bash
curl -X POST http://localhost:8080/api/authorize \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"wrong"}'
```

**Response:** `401 Unauthorized` with body `Unauthorized`

---

## Project structure

```
login-app/
├── src/
│   ├── main/
│   │   ├── java/com/loginapp/
│   │   │   ├── LoginAppApplication.java      # Spring Boot entry point
│   │   │   ├── controller/
│   │   │   │   └── AuthorizationController.java
│   │   │   └── dto/
│   │   │       └── LoginRequest.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

---

## Configuration

| Property              | Default | Description           |
|-----------------------|---------|-----------------------|
| `server.port`         | 8080    | HTTP server port     |
| `spring.application.name` | login-app | Application name |

Override in `application.properties` or via environment variables (e.g. `SERVER_PORT=9090`).

---

## Creating the GitHub repository

Since this project is intended for a GitHub repo named **login-app**, you can create and push it as follows.

### Option A: Create repo on GitHub, then push

1. On [GitHub](https://github.com/new), create a new repository named **login-app** (no README, no .gitignore).
2. In this project directory, run:

```bash
cd login-app-api
git init
git add .
git commit -m "Initial commit: Spring Boot authorize API"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/login-app.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username (or your org name).

### Option B: Using GitHub CLI (if installed)

```bash
cd login-app-api
git init
git add .
git commit -m "Initial commit: Spring Boot authorize API"
gh repo create login-app --private --source=. --push
```

Use `--public` instead of `--private` if you want a public repo.

---

## License

This project is provided as-is for use and modification.
