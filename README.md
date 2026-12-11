# Distributed-Systems

A university project for the Distributed Systems course: **PetCare**, a Spring Boot web application backed by PostgreSQL.

## Tech stack

| Component | Version |
|-----------|---------|
| Java | 21 |
| Spring Boot | 4.1.3 (Web MVC, Data JPA, Thymeleaf, Validation, Actuator, DevTools) |
| Lombok | managed by Spring Boot |
| PostgreSQL | 16 (via Docker) |
| Maven | 3.10.2 (via the included wrapper `mvnw`, no install needed) |

## Repository layout

```
.
├── app/                  # Spring Boot application (package gr.hua.dit.petcare)
│   ├── pom.xml
│   ├── mvnw / mvnw.cmd   # Maven wrapper
│   └── src/main/resources/application.yaml
├── docs/                 # Project documentation (placeholder)
├── external-service/     # External service (placeholder)
├── docker-compose.yml    # PostgreSQL database
└── .env.example          # Template for database credentials
```

## Prerequisites

- **JDK 21**: check with `java -version`
- **Docker** and **Docker Compose**: check with `docker compose version`
- Git

## Getting started

### 1. Clone the repository

```bash
git clone <repo-url>
cd Distributed-Systems
```

### 2. Create your `.env` file

```bash
cp .env.example .env
```

Edit `.env` and set your own password. `.env` is git-ignored, so **never commit it**.

```
DB_USER=petcare
DB_PASSWORD=change_me
```

### 3. Start the database

From the repository root:

```bash
docker compose up -d
```

This starts PostgreSQL 16 on `localhost:5432` with a database named `petcare`. Data is kept in the `dbdata` Docker volume.

Useful commands:

```bash
docker compose ps        # check that it is running
docker compose logs db   # view database logs
docker compose down      # stop it (data is kept)
docker compose down -v   # stop it and delete all data
```

### 4. Run the application

Docker Compose reads `.env` on its own, but **Spring Boot does not**. Export the variables into your shell before running the app:

**Linux / macOS**

```bash
set -a; source .env; set +a
cd app
./mvnw spring-boot:run
```

**Windows (PowerShell)**

```powershell
Get-Content .env | ForEach-Object { $k, $v = $_ -split '=', 2; Set-Item "env:$k" $v }
cd app
.\mvnw.cmd spring-boot:run
```

**IntelliJ IDEA:** open `app/` as a Maven project. In the run configuration for `PetcareApplication`, set the environment variables to `DB_USER=petcare;DB_PASSWORD=<your password>`.

### 5. Check that it works

```bash
curl http://localhost:8080/actuator/health
```

Expected response:

```json
{"status":"UP"}
```

If the status is `DOWN` or the app fails at startup, check that the database container is running and that the environment variables are set.

## Configuration notes

- Datasource: `jdbc:postgresql://localhost:5432/petcare` (see `app/src/main/resources/application.yaml`)
- `spring.jpa.hibernate.ddl-auto: update`: Hibernate creates and updates tables from the entity classes automatically.
- Only the `health` Actuator endpoint is exposed.

## Running tests

```bash
cd app
./mvnw test
```

> Note: the default `contextLoads` test starts the full application context, so the database must be running and the environment variables must be set.
