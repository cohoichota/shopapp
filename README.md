# ShopApp

ShopApp is a Spring Boot application built with Java 17. It serves as a backend service utilizing modern technologies for database management, caching, security, and messaging.

## Tech Stack

- **Framework:** Spring Boot (v4.0.7)
- **Language:** Java 17
- **Database:** PostgreSQL (with Spring Data JPA)
- **Caching:** Redis
- **Security:** Spring Security, JWT (JSON Web Tokens), OAuth2 Client
- **Message Broker:** Apache Kafka
- **Database Migration:** Flyway
- **API Documentation:** Springdoc OpenAPI (Swagger)
- **Utilities:** Lombok, ModelMapper, JavaFaker

## Prerequisites

Before running the application, ensure you have the following installed:

- **Java 17** or higher
- **Maven**
- **Docker & Docker Compose** (for running PostgreSQL and Redis containers)

## Getting Started

### 1. Start the Infrastructure (Docker Compose)

The project includes a `docker-compose.yml` file to quickly spin up the necessary dependencies: PostgreSQL, pgAdmin (for database management), and Redis.

Run the following command in the root directory:

```bash
docker-compose up -d
```

This will start:
- **PostgreSQL** on port `5432` (Database: `ShopApp`, User: `postgres`)
- **pgAdmin** on port `5050` (Email: `admin@admin.com`, Password: `admin`)
- **Redis** on port `6379`

### 2. Configure the Application

The main configuration file is located at `src/main/resources/application.yml`. You may want to review or update the following environment variables if your setup differs:

- `SPRING_DATASOURCE_URL` (default: `jdbc:postgresql://localhost:5432/ShopApp`)
- `POSTGRES_PASSWORD` (default: `Abc123456789@`)
- `REDIS_HOST` (default: `localhost`)
- `REDIS_PORT` (default: `6379`)

**Note on OAuth2:** If you plan to use Facebook login, update the `clientId` and `clientSecret` under `spring.security.oauth2.client.registration.facebook` in `application.yml`.

### 3. Run the Application

You can start the Spring Boot application using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

The application will start on port `8088`. The API base path is configured as `/api/v1`.

## Database Migration

Flyway is integrated into the project for database version control. Migrations are automatically applied on startup and are located in `src/main/resources/db/migration`. 

*Note: The `hibernate.ddl-auto` property is currently set to `update` for development convenience.*

## API Documentation

Swagger UI is configured for easy API testing and documentation. Once the application is running, you can access it at:

- **Swagger UI:** [http://localhost:8088/swagger-ui.html](http://localhost:8088/swagger-ui.html)
- **API Docs (JSON):** [http://localhost:8088/api-docs](http://localhost:8088/api-docs)

## Health Check & Monitoring

Spring Boot Actuator is enabled. You can check the health and info endpoints at:

- **Actuator Base Path:** [http://localhost:8088/api/v1/actuator](http://localhost:8088/api/v1/actuator)
