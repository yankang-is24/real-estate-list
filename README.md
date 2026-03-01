# Real Estate List (Spring Boot + Kotlin + React + TypeScript)

Minimal full-stack project that displays a list of properties and groups them by address.

## Prerequisites

- Java 21
- Maven 3.9+
- Node.js 18+
- npm 9+

## Run Backend

```bash
./mvnw spring-boot:run
```

Backend endpoint:
- `GET http://localhost:8080/api/properties`

## Run Frontend

```bash
cd frontend
npm install
npm start
```

Frontend runs on:
- `http://localhost:3000`

The frontend uses a proxy to call backend API routes.

## Candidate Exercise

See `ASSIGNMENT.md` for candidate-facing instructions.
