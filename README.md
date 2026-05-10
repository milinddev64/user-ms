# User Microservice (user-ms)

A RESTful CRUD microservice for managing user data, built with **Spring Boot 3.5.5**, **Spring Data JPA**, **Lombok**, and **PostgreSQL**.

---

## Tech Stack

| Technology            | Version / Detail            |
|-----------------------|-----------------------------|
| Java                  | 21                          |
| Spring Boot           | 3.5.5                       |
| Spring Data JPA       | (via starter)               |
| PostgreSQL            | 12+ (PostgreSQL JDBC Driver)|
| Lombok                | Latest                      |
| Bean Validation       | Jakarta Validation (via starter) |
| DB Migrations         | Flyway                      |
| Build Tool            | Maven (with Maven Wrapper)  |
| Containerisation      | Docker (multi-stage build)  |

---

## Project Structure

```
user-ms/
├── src/main/java/com/
│   ├── UserMsApplication.java           # Spring Boot entry point
│   ├── controller/
│   │   └── UserController.java          # REST API endpoints
│   ├── dto/
│   │   ├── UserRequest.java             # Inbound DTO (with validation)
│   │   └── UserResponse.java            # Outbound DTO
│   ├── entity/
│   │   └── User.java                    # JPA entity
│   ├── exception/
│   │   ├── DuplicateResourceException.java
│   │   ├── GlobalExceptionHandler.java  # Centralised error handling
│   │   └── ResourceNotFoundException.java
│   ├── mapper/
│   │   └── UserMapper.java             # Entity ↔ DTO mapping
│   ├── repository/
│   │   └── UserRepository.java         # Spring Data JPA repository
│   ├── service/
│   │   ├── UserService.java            # Service interface
│   │   └── UserServiceImpl.java        # Service implementation
│   └── util/
│       └── IdGenerator.java            # Unique user ID generation
├── src/main/resources/
│   ├── application.properties           # App & DB configuration
│   └── db/migration/
│       └── V1__create_users_table.sql   # Flyway: initial schema
├── pom.xml                              # Maven dependencies
├── mvnw / mvnw.cmd                      # Maven Wrapper scripts
├── Dockerfile                           # Multi-stage Docker build
├── .dockerignore                        # Docker build context exclusions
└── README.md
```

---

## Prerequisites

Before running the application, ensure you have:

1. **Java 21+** installed  
   ```bash
   java -version
   ```
2. **PostgreSQL 12+** installed and running  
   ```bash
   psql --version
   ```
3. **Docker** (optional, for containerised deployment)
   ```bash
   docker --version
   ```
4. **Git** (to clone the repo)

> [!NOTE]
> Maven does **not** need to be installed separately — the project includes the Maven Wrapper (`mvnw`).

---

## Database Setup

1. Start your PostgreSQL server.

2. Create the database:
   ```sql
   CREATE DATABASE springboot_projects;
   ```

3. Update credentials in `src/main/resources/application.properties` if they differ from the defaults:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/springboot_projects
   spring.datasource.username=admin
   spring.datasource.password=admin
   ```

> [!IMPORTANT]
> The `users` table is created automatically by **Flyway** on first startup (`V1__create_users_table.sql`). Hibernate is set to `validate` — it checks the schema matches the entity but never modifies the database.

> [!TIP]
> To add future schema changes, create a new file like `V2__add_address_column.sql` in `src/main/resources/db/migration/`. Flyway applies migrations in version order and tracks them in its `flyway_schema_history` table.

---

## How to Run

### Using Maven Wrapper (recommended)

```bash
# Clone the repository
git clone <repo-url>
cd user-ms

# Run the application
./mvnw spring-boot:run
```

### Using Maven (if installed globally)

```bash
mvn spring-boot:run
```

### Building & running the JAR

```bash
# Build
./mvnw clean package -DskipTests

# Run
java -jar target/user-ms-0.0.1-SNAPSHOT.jar
```

The application starts on **http://localhost:8080**.

### Using Docker

```bash
# Build the Docker image
docker build -t user-ms .

# Run the container
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/springboot_projects \
  -e SPRING_DATASOURCE_USERNAME=admin \
  -e SPRING_DATASOURCE_PASSWORD=admin \
  user-ms
```

> [!NOTE]
> `host.docker.internal` allows the container to reach PostgreSQL running on your host machine (macOS/Windows). On Linux, use `--network host` or the host's IP instead.

> [!TIP]
> Pass `--spring.profiles.active=prod` at the end of the `docker run` command to activate the production profile.

---

## API Endpoints

Base URL: `http://localhost:8080/api/v1/users`

| Method   | Endpoint             | Description            | Request Body          |
|----------|----------------------|------------------------|-----------------------|
| `GET`    | `/api/v1/users`      | Get all users          | —                     |
| `GET`    | `/api/v1/users/{userId}` | Get user by ID     | —                     |
| `POST`   | `/api/v1/users`      | Create a new user      | JSON (`UserRequest`)  |
| `PUT`    | `/api/v1/users/{userId}` | Update a user by ID | JSON (`UserRequest`)  |
| `DELETE` | `/api/v1/users/{userId}` | Delete a user by ID | —                     |

### Request Body (JSON) — `UserRequest`

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phone": "9876543210",
  "age": 30
}
```

### Response Body (JSON) — `UserResponse`

```json
{
  "userId": "USR-a1b2c3",
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phone": "9876543210",
  "age": 30,
  "createdAt": "2026-05-10T12:00:00",
  "updatedAt": "2026-05-10T12:00:00"
}
```

### Example cURL Commands

**Create a user:**
```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{"firstName": "John", "lastName": "Doe", "email": "john.doe@example.com", "phone": "9876543210", "age": 30}'
```

**Get all users:**
```bash
curl http://localhost:8080/api/v1/users
```

**Get user by ID:**
```bash
curl http://localhost:8080/api/v1/users/USR-a1b2c3
```

**Update a user:**
```bash
curl -X PUT http://localhost:8080/api/v1/users/USR-a1b2c3 \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Jane", "lastName": "Doe", "email": "jane.doe@example.com", "phone": "9876543210", "age": 28}'
```

**Delete a user:**
```bash
curl -X DELETE http://localhost:8080/api/v1/users/USR-a1b2c3
```

---

## Configuration

Key properties in `application.properties`:

| Property                              | Value                        | Description                     |
|---------------------------------------|------------------------------|---------------------------------|
| `server.port`                         | `8080`                       | Server port                     |
| `server.servlet.context-path`        | `/api/v1`                    | API version prefix              |
| `spring.datasource.url`              | `jdbc:postgresql://localhost:5432/springboot_projects` | PostgreSQL connection URL |
| `spring.jpa.hibernate.ddl-auto`      | `validate`                   | Validates schema (Flyway owns DDL) |
| `spring.flyway.enabled`             | `true`                       | Enable Flyway auto-migration    |
| `spring.flyway.baseline-on-migrate` | `true`                       | Baseline existing databases     |
| `spring.jpa.show-sql`               | `true`                       | Log SQL queries to console      |
| `spring.jpa.open-in-view`           | `false`                      | Disable lazy-loading in views   |
| `spring.datasource.hikari.maximum-pool-size` | `10`               | Max DB connection pool size     |

---

## License

This project is for demo/learning purposes.
