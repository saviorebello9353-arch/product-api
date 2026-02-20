# Product API - Zest India Assignment

## Tech Stack
- Java 17
- Spring Boot 3
- PostgreSQL
- Spring Security (JWT + Refresh Token)
- JUnit 5 + Mockito
- Swagger
- Docker

## Features
- Full CRUD for Products
- Pagination support
- Role-based authentication
- JWT with refresh token rotation
- Global exception handling
- Async processing
- Dockerized deployment

## Default Admin Credentials
Username: admin
Password: admin123

## Run Locally
1. Create PostgreSQL database: productdb
2. Update application.yml
3. Run:
   mvn clean install
   mvn spring-boot:run

## Swagger
http://localhost:8086/swagger-ui/index.html

## Run with Docker
mvn clean package
docker-compose up --build

## API Base URL
/api/v1/
