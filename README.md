# E-Banking Project

A simple e-banking backend application built with Spring Boot and PostgreSQL.

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.6** (WebMVC, Data JPA)
- **PostgreSQL**
- **Lombok**
- **Springdoc OpenAPI** (Swagger UI)
- **Maven**

## Project Structure

```text
ebanking-project/
└── ebanking-backend/    # Spring Boot backend service
```

## Features

- Manage customers (create, read, update, delete, search)
- Manage bank accounts (`CurrentAccount` and `SavingAccount`)
- Perform account operations (debit, credit, transfer)
- View account operation history (with pagination)

## Getting Started

### Prerequisites

- Java 17+
- PostgreSQL running on `localhost:5432`

### Configuration

Update the database credentials in `ebanking-backend/src/main/resources/application.properties` if needed:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ebanking?createDatabaseIfNotExist=true
spring.datasource.username=postgres
spring.datasource.password=1234
```

### Run the Application

```bash
cd ebanking-backend
./mvnw spring-boot:run
```
