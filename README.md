# ColdChain Storage Platform

## Overview

ColdChain Storage Platform is a RESTful API built for managing available storage capacity in refrigerated cold rooms across logistics centers in Peru. It follows Domain-Driven Design (DDD), layered architecture (`domain`, `application`, `infrastructure`, `interfaces`), CQRS, JPA auditing, optimistic locking, automatic data seeding on startup, and OpenAPI (Swagger UI) documentation.

## Authorship

- **Author:** Carlos Matthew Salcedo Correa
- **Code:** u202421065
- **GitHub Repository:** https://github.com/Matthewnhfe/eb7793u202421065.git

## Tech Stack
- Java 27
- Spring Boot 4.2.0
- Spring Data JPA & Hibernate 
- MySQL 
- Project Lombok
- Springdoc OpenAPI (Swagger UI)

## API Endpoints

- `GET /api/v1/cold-rooms` — Retrieves all cold rooms with their `availableCapacity`, `activeBookingId` (including `null`), and dynamically calculated `roomStatus` (`AVAILABLE` or `UNAVAILABLE`).

- Access Swagger UI at `http://localhost:8080/swagger-ui/index.html`.
