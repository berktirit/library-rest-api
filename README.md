# Library REST API

A clean, production-ready **Spring Boot 3** REST API for managing **authors, publishers, categories, books, and borrowings**.

The project follows a **DTO-first** controller design to avoid lazy-loading/serialization pitfalls and ships with **Flyway** migrations, **OpenAPI/Swagger UI**, and **H2 (dev) / PostgreSQL (prod)** profiles.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Domain Model](#domain-model)
- [API Design (DTOs)](#api-design-dtos)
- [Quick Start (Dev / H2)](#quick-start-dev--h2)
- [Run with PostgreSQL](#run-with-postgresql)
- [Database Migrations](#database-migrations)
- [API Docs & Tools](#api-docs--tools)
- [Example Requests (cURL)](#example-requests-curl)
- [Error Model](#error-model)
- [Configuration & Profiles](#configuration--profiles)
- [Project Structure](#project-structure)
- [Development Notes](#development-notes)
- [License](#license)

---

## Features

- CRUD for **Authors**, **Publishers**, **Categories**, **Books**
- **Borrowing workflow** (decrease book stock on borrow, prevent borrow when stock is zero)
- **Strict DTO responses** from controllers (no entities in API responses)
- **Flyway** versioned migrations (e.g., `V1__init`, `V2__add_email_to_borrowing`)
- **OpenAPI/Swagger UI** for interactive docs
- Two profiles:
  - `dev`: in-memory **H2**
  - `prod`: **PostgreSQL**

---

## Tech Stack

- **Java 21**
- **Spring Boot 3.3.x** (Web, Data JPA, Validation)
- **Hibernate 6**
- **Flyway** for DB migrations
- **H2** (dev), **PostgreSQL** (prod)
- **springdoc-openapi** for API docs
- **Lombok** (optional convenience)

---

## Domain Model

- **Author**: `id`, `name`, `birthDate`, `country`
- **Publisher**: `id`, `name`, `establishmentYear`, `address`
- **Category**: `id`, `name`, `description`
- **Book**: `id`, `name`, `publicationYear`, `stock` (default **0**), relations to Author, Publisher, Categories (many-to-many)
- **BookBorrowing**: `id`, relation to Book, `borrowerName`, `borrowerEmail` (added in V2), `borrowingDate`, `returnDate`

---

## API Design (DTOs)

Controllers **only** accept/return DTOs. Below are representative shapes.

### Author
**Request**
```json
{ "name": "George Orwell", "birthDate": "1903-06-25", "country": "UK" }
```
**Response**
```json
{ "id": 1, "name": "George Orwell", "birthDate": "1903-06-25", "country": "UK" }
```

### Publisher
**Request**
```json
{ "name": "Secker & Warburg", "establishmentYear": 1935, "address": "London" }
```
**Response**
```json
{ "id": 1, "name": "Secker & Warburg", "establishmentYear": 1935, "address": "London" }
```

### Category
**Request**
```json
{ "name": "Dystopia", "description": "Dystopian novels" }
```
**Response**
```json
{ "id": 1, "name": "Dystopia", "description": "Dystopian novels" }
```

### Book
**Request**
```json
{
  "authorId": 1,
  "publisherId": 1,
  "name": "1984",
  "publicationYear": 1949,
  "stock": 3,
  "categoryIds": [1]
}
```
**Response** (flattened relations)
```json
{
  "id": 1,
  "name": "1984",
  "publicationYear": 1949,
  "stock": 3,
  "authorId": 1,
  "authorName": "George Orwell",
  "publisherId": 1,
  "publisherName": "Secker & Warburg",
  "categories": [
    { "id": 1, "name": "Dystopia", "description": "Dystopian novels" }
  ]
}
```

### BookBorrowing
**Request**
```json
{
  "bookId": 1,
  "borrowerName": "Alice",
  "borrowerEmail": "alice@example.com",
  "borrowingDate": "2025-10-24"
}
```
**Response**
```json
{
  "id": 1,
  "bookId": 1,
  "bookName": "1984",
  "borrowerName": "Alice",
  "borrowerEmail": "alice@example.com",
  "borrowingDate": "2025-10-24",
  "returnDate": null
}
```

---

## Quick Start (Dev / H2)

**Requirements**
- Java **21**
- Maven **3.9+**

**Run (H2 in-memory)**
```bash
# from project root
mvn clean package
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

**What you get**
- App: <http://localhost:8080>
- Swagger UI: <http://localhost:8080/swagger-ui/index.html>
- H2 console: <http://localhost:8080/h2-console>
  - JDBC URL: `jdbc:h2:mem:library_db`
  - User: `sa`
  - Password: *(empty)*

> The `dev` profile uses an in-memory DB that resets on restart.

---

## Run with PostgreSQL

**Requirements**
- PostgreSQL **14+**

**Environment variables (recommended)**
```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/librarydb
export SPRING_DATASOURCE_USERNAME=library
export SPRING_DATASOURCE_PASSWORD=secret
export SPRING_JPA_HIBERNATE_DDL_AUTO=validate
```

**Run (prod)**
```bash
mvn clean package
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

**Notes**
- Flyway runs migrations automatically on startup.
- Ensure the database/schema exist and the user has privileges.

---

## Database Migrations

- **V1__init**: creates core tables (author, publisher, category, book, book_category, book_borrowing, …)
- **V2__add_email_to_borrowing**: adds `borrower_email` to `book_borrowing`

Flyway runs at startup for both `dev` and `prod`.

---

## API Docs & Tools

- **Swagger UI**: `GET /swagger-ui/index.html`
- **OpenAPI JSON**: `GET /v3/api-docs`
- **H2 Console (dev)**: `GET /h2-console`

---

## Example Requests (cURL)

### Create an Author
```bash
curl -s -X POST http://localhost:8080/api/authors   -H "Content-Type: application/json"   -d '{"name":"George Orwell","birthDate":"1903-06-25","country":"UK"}'
```

### Create a Publisher
```bash
curl -s -X POST http://localhost:8080/api/publishers   -H "Content-Type: application/json"   -d '{"name":"Secker & Warburg","establishmentYear":1935,"address":"London"}'
```

### Create a Category
```bash
curl -s -X POST http://localhost:8080/api/categories   -H "Content-Type: application/json"   -d '{"name":"Dystopia","description":"Dystopian novels"}'
```

### Create a Book
```bash
curl -s -X POST http://localhost:8080/api/books   -H "Content-Type: application/json"   -d '{
        "authorId":1,
        "publisherId":1,
        "name":"1984",
        "publicationYear":1949,
        "stock":3,
        "categoryIds":[1]
      }'
```

### Borrow a Book (decrements stock, fails if stock == 0)
```bash
curl -s -X POST http://localhost:8080/api/borrowings   -H "Content-Type: application/json"   -d '{
        "bookId":1,
        "borrowerName":"Alice",
        "borrowerEmail":"alice@example.com",
        "borrowingDate":"2025-10-24"
      }'
```

### Delete a Category (returns a message DTO)
```bash
curl -s -X DELETE http://localhost:8080/api/categories/1
# -> { "message": "Category deleted" }
```

---

## Error Model

All errors return a consistent payload:

```json
{
  "error": "NOT_FOUND",
  "message": "Author not found",
  "status": 404,
  "path": "/api/authors/999",
  "timestamp": "2025-10-24T15:10:45.123Z"
}
```

Common business errors:
- Borrow when `stock == 0` → `409 CONFLICT` with message like `"No stock"`

---

## Configuration & Profiles

Typical setup (YAML shown for clarity).

`application.yml`
```yaml
spring:
  application:
    name: libraryrestapi
```

`application-dev.yml` (H2)
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:library_db;DB_CLOSE_DELAY=-1;MODE=PostgreSQL
    driver-class-name: org.h2.Driver
    username: sa
    password:
  jpa:
    hibernate:
      ddl-auto: validate
    open-in-view: false
  h2:
    console:
      enabled: true
      path: /h2-console
```

`application-prod.yml` (PostgreSQL)
```yaml
spring:
  datasource:
    url: ${SPRING_DATASOURCE_URL}
    username: ${SPRING_DATASOURCE_USERNAME}
    password: ${SPRING_DATASOURCE_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: validate
    open-in-view: false

server:
  port: 8080
```

> Use `-Dspring-boot.run.profiles=dev` or `prod` to pick a profile.

---

## Project Structure

```
src
├─ main
│  ├─ java/com/example/libraryrestapi
│  │  ├─ controller/          # REST controllers (DTO in/out)
│  │  ├─ domain/              # JPA entities
│  │  ├─ dto/                 # Request/Response DTOs
│  │  ├─ mapper/              # MapStruct mappers (Entity ↔ DTO)
│  │  ├─ repository/          # Spring Data JPA repos
│  │  ├─ service/             # Business services
│  │  ├─ exception/           # NotFoundException, BusinessException, ...
│  │  └─ config/              # Swagger, etc.
│  └─ resources
│     ├─ application.yml
│     ├─ application-dev.yml
│     ├─ application-prod.yml
│     └─ db/migration/
│        ├─ V1__init.sql
│        └─ V2__add_email_to_borrowing.sql
└─ test
   └─ ... (your tests)
```

---

## Development Notes

- **DTO-only controllers** prevent Jackson from touching lazy proxies (no `ByteBuddyInterceptor` errors), keep your public API stable, and avoid recursive graphs.
- Keep **`open-in-view: false`** to catch N+1 and ensure services load everything needed inside transactions.
- `stock` has a DB default of **0**; set it explicitly in requests when needed.
- Prefer **MapStruct** for mapping; it’s fast and keeps controllers/services clean.

---
