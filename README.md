# Patient Service – Spring Boot (Java 21)

A backend microservice built using **Spring Boot 3** and **Java 21**, demonstrating
clean layered architecture, database indexing, performance awareness, and
containerized deployment.

## Tech Stack
- Java 21
- Spring Boot 3
- Spring Data JPA / Hibernate
- PostgreSQL 16
- JUnit 5 & Mockito
- Docker & Docker Compose

## Architecture
Layered structure:
- controller
- service
- repository
- entity
- dto
- config

DTOs are used to separate API contracts from persistence entities.

## Database & Indexing
- UUID primary key
- Unique B+ tree index on `email`
- Indexes verified directly in PostgreSQL using `\d`
- Query execution validated using `EXPLAIN ANALYZE`

Indexed lookup:
```sql
SELECT * FROM patient WHERE email = ?;
# shivaniharale-springboot-java21-patient-service
