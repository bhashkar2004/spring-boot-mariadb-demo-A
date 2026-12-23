# Employee Management

Reusable Spring Boot module packaged as a Maven JAR for the `modulith-parent` application.

## Domain
- Entity: `Employee`
- MariaDB table: `employees`
- REST base path: `/api/employees`
- CRUD operations: `POST`, `GET`, `GET /{id}`, `PUT /{id}`, `DELETE /{id}`
- Java: 21; Spring Boot dependency baseline: 3.5.9

## Build
```bash
mvn clean install
```

This repository intentionally has no `@SpringBootApplication` main class and no datasource configuration. The parent application owns application startup, component scanning, entity/repository scanning, and database configuration.
