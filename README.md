# Chowk

A multi-vendor marketplace where independent sellers list products and buyers shop across all of them in one place.

## Repository layout

```
chowk/
├── backend/
│   └── <service>/     # one standalone Spring Boot service per folder, each with its own pom.xml
└── frontend/          # React web app
```

There is no parent `pom.xml`. Each service builds and runs on its own.

## Services

| Service        | Path                     | Responsibility                                  | Status   |
|----------------|--------------------------|-------------------------------------------------|----------|
| auth-service   | `backend/auth-service`   | Registration, login, tokens, roles              | Exists   |
| frontend       | `frontend`               | React web app for buyers and sellers            | Planned  |

Add a row here when a new service is created under `backend/`.

## Tech stack

| Layer      | Technology                                   |
|------------|----------------------------------------------|
| Language   | Java 21                                      |
| Framework  | Spring Boot 4.1.3, Spring Security 7         |
| Build      | Maven (per-service, via `./mvnw`)            |
| Database   | PostgreSQL 18 (one database per service)     |
| Migrations | Flyway                                       |
| Frontend   | React                                        |

## Local setup

### Prerequisites

- JDK 21
- PostgreSQL 18, running locally
- Node.js (once the frontend exists)

### 1. Create the database

```bash
createdb chowk_auth
```

### 2. Point auth-service at it

`backend/auth-service/src/main/resources/application.yaml` does not configure a datasource yet. Until it does, pass the connection details as environment variables:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/chowk_auth
export SPRING_DATASOURCE_USERNAME=<your-postgres-user>
export SPRING_DATASOURCE_PASSWORD=<your-postgres-password>
```

### 3. Run auth-service

```bash
cd backend/auth-service
./mvnw spring-boot:run
```

On startup, Flyway applies any migrations in `src/main/resources/db/migration`.

### Run the tests

```bash
cd backend/auth-service
./mvnw test
```

## Status

- [x] `auth-service`: project skeleton (Spring Boot app, Maven wrapper, JPA, Flyway, Security, Actuator)
- [ ] `auth-service`: datasource config, schema migrations, auth endpoints
- [ ] `frontend`: React app
- [ ] Other marketplace services (not yet defined)
