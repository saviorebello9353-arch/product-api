# Product API - Zest India Assignment

This is a Spring Boot based REST API built as part of the Zest India assignment.  
The application is secured using JWT authentication and uses PostgreSQL as the database.  
It is fully Dockerized for easy setup and deployment.

------------------------------------------------------------

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Security (JWT + Refresh Token)
- PostgreSQL
- Spring Data JPA (Hibernate)
- Swagger (OpenAPI)
- JUnit 5 + Mockito
- Docker & Docker Compose

------------------------------------------------------------

## Architecture Overview

The project follows a layered architecture for clean separation of concerns:

Controller Layer  
Handles REST endpoints and request/response mapping.

Service Layer  
Contains business logic and validation.

Repository Layer  
Uses Spring Data JPA to interact with PostgreSQL.

Security Layer  
Implements JWT authentication, role-based authorization, password encryption using BCrypt, and refresh token handling.

Database  
PostgreSQL database running either locally or inside a Docker container.

------------------------------------------------------------

## Features

- Full CRUD operations for Products
- Product–Item relationship
- Pagination support
- Role-based authentication (Admin/User)
- JWT Access Token and Refresh Token
- Global exception handling
- Async processing
- Dockerized deployment
- Swagger API documentation

------------------------------------------------------------

## Default Admin Credentials

The application creates a default admin user at startup (if not already present).

Username: admin  
Password: admin123

------------------------------------------------------------

## Running the Application

### Run Locally (Without Docker)

1. Create a PostgreSQL database named:

   productdb

2. Update database credentials in `application.yml`.

3. Build and run the application:

   mvn clean install  
   mvn spring-boot:run

4. Access Swagger UI:

   http://localhost:8086/swagger-ui/index.html

------------------------------------------------------------

### Run With Docker

1. Build the project:

   mvn clean package

2. Start containers:

   docker compose up --build

This will start:
- Spring Boot application container
- PostgreSQL container

3. Access Swagger:

   http://localhost:8086/swagger-ui/index.html

To stop containers:

docker compose down

------------------------------------------------------------

## API Base URL

/api/v1/

------------------------------------------------------------

## Testing

Run unit tests using:

mvn test

------------------------------------------------------------

The repository includes:
- Complete source code
- Dockerfile
- docker-compose.yml
- Setup instructions

The application can be cloned and started using Docker with minimal configuration.