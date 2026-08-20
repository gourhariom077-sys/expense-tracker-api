# Expense Tracker REST API

A backend REST API for tracking personal expenses. Built as a learning
project to work through the full Spring Boot stack — from entity design
to authentication.

## What it does

- **Categories** — Food, Travel, Rent, and so on
- **Expenses** — title, amount, date, and the category it belongs to
- One category can hold many expenses (one-to-many relationship)

Beyond basic CRUD, the API is meant to answer the questions that make
expense tracking useful: how much was spent in total, how it breaks down
by category, and what was spent in a given date range.

## Tech Stack

- Java 21
- Spring Boot 3.5.16
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven

## Architecture

Layered, with each layer having a single responsibility:

Controller → Service → Repository → Entity → PostgreSQL

- **Controller** — handles HTTP, nothing else
- **Service** — business rules and validation
- **Repository** — database access via Spring Data JPA
- **Entity** — JPA mapping to database tables

## Status

Work in progress. Currently building out category management.

- [x] Project setup, PostgreSQL connection
- [x] Category entity and repository
- [ ] Category CRUD with service layer and global exception handling
- [ ] Expense entity with category relationship
- [ ] DTOs and request validation
- [ ] Summary, filtering and pagination
- [ ] API documentation with Swagger
- [ ] JWT authentication
- [ ] Unit tests