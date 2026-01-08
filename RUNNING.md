# RUNNING (Step by Step)

## Prerequisites

- Java 17+ (21 recommended)
- Maven 3.9+
- ## 1) Configure the app

This project uses **two embedded H2 databases** (in-memory) by default.

- Primary DB: primarydb
- Secondary DB: secondarydb

You can inspect them using the H2 console at http://localhost:8080/h2-console.

## 2) Configure the app

Default config is in `src/main/resources/application.yml`:

- **Primary DB (Postgres)**: `jdbc:postgresql://localhost:5432/appdb`
- **Secondary DB (MySQL)**: `jdbc:mysql://localhost:3306/ordersdb...`


## 3) Run the Spring Boot app

```bash
./mvnw spring-boot:run (Windows: mvnw.cmd spring-boot:run)
```

On startup, Flyway will run migrations for both databases.

## 4) Test with curl

### Create a customer (Postgres)

```bash
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d "{\"name\":\"Aaqil\",\"email\":\"aaqil@example.com\"}"
```

### List customers (Postgres)

```bash
curl http://localhost:8080/api/customers
```

### Create an order (MySQL)

```bash
curl -X POST http://localhost:8080/api/orders -H "Content-Type: application/json" -d "{\"customerEmail\":\"aaqil@example.com\",\"amount\":120.50}"
```

### List orders (MySQL)

```bash
curl http://localhost:8080/api/orders
```

Filter by email:

```bash
curl "http://localhost:8080/api/orders?customerEmail=aaqil@example.com"
```

## 5) Stop the app

Stop the Spring Boot process (Ctrl+C).


## Extra: runtime DB selection demo

These calls prove the app can choose **primary vs secondary database at runtime**:

```bash
curl "http://localhost:8080/api/db/ping?db=PRIMARY"
curl "http://localhost:8080/api/db/ping?db=SECONDARY"
```
