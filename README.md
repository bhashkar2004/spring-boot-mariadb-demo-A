# Spring Boot + MariaDB CRUD Demo

A small Maven Spring Boot application with one JPA entity (`Employee`) and REST CRUD APIs.

## Requirements

- JDK 21 or later
- Maven 3.6.3 or later
- MariaDB Server

## 1. Create the database

Log in to MariaDB and run:

```sql
CREATE DATABASE spring_demo;
```

## 2. Configure the connection

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/spring_demo
spring.datasource.username=root
spring.datasource.password=YOUR_MARIADB_PASSWORD
```

Use your actual MariaDB username and password.

## 3. Build and run

```bash
mvn clean compile
mvn spring-boot:run
```

Or package and run:

```bash
mvn clean package
java -jar target/spring-boot-mariadb-demo-0.0.1-SNAPSHOT.jar
```

Hibernate creates/updates the `employees` table automatically because `spring.jpa.hibernate.ddl-auto=update` is configured.

## REST endpoints

Base URL: `http://localhost:8080/api/employees`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | List employees |
| GET | `/api/employees/{id}` | Get employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

### Create employee example

```bash
curl -X POST http://localhost:8080/api/employees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Alex","email":"alex@example.com"}'
```

### List employees

```bash
curl http://localhost:8080/api/employees
```

## Notes

- The project uses Spring Boot 3.5.9, Spring Data JPA, and the MariaDB JDBC driver.
- `ddl-auto=update` is convenient for a demo. For production, use a migration tool such as Flyway or Liquibase and manage schema changes explicitly.
- Do not commit real database passwords to Git.
