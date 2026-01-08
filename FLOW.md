# FLOW (Architecture & Request Flow)

## High-level architecture

A single Spring Boot service connects to **two databases**:

- **Primary DB (Postgres)**: Customer data
- **Secondary DB (MySQL)**: Order data

Each database has its own:

- `DataSource` (Hikari connection pool)
- JPA `EntityManagerFactory`
- `PlatformTransactionManager`
- Flyway migrations folder

## Package layout

- `com.aaqil.springboot2databases.customer.*`
  - Postgres entities + repositories + service + controller
- `com.aaqil.springboot2databases.order.*`
  - MySQL entities + repositories + service + controller
- `com.aaqil.springboot2databases.config.*`
  - Two DB configurations and Flyway setup

## Request flow examples

### Create customer (Postgres)

1. `POST /api/customers`
2. `CustomerController` validates request
3. `CustomerService.create()` runs under `primaryTransactionManager`
4. `CustomerRepository` persists `Customer` via `primaryEntityManagerFactory`
5. Data stored in Postgres `customers` table

### Create order (MySQL)

1. `POST /api/orders`
2. `OrderController` validates request
3. `OrderService.create()` runs under `secondaryTransactionManager`
4. `OrderRepository` persists `OrderEntity` via `secondaryEntityManagerFactory`
5. Data stored in MySQL `orders` table

## Why this is Ã¢â‚¬Å“modern / optimizedÃ¢â‚¬Â

- Clear separation by package + explicit transaction managers.
- Uses Spring Boot 3 + Jakarta packages.
- Uses HikariCP (default in Boot) with per-DB pools.
- Uses Flyway migrations (repeatable, automated schema management) for both databases.
- Avoids legacy patterns like global static `EntityManager`, `OpenSessionInView=true`, or mixing repositories across DBs.

## Requirement-driven DB selection

There are **two common requirement styles**:

### 1) Static by module (recommended)

This repo uses this pattern for the main business flows:

- **Customer** requirements â†’ Postgres-style (here: H2 `primarydb`) via:
  - repositories in `com.aaqil.springboot2databases.customer.*`
  - `@Transactional(transactionManager = "primaryTransactionManager")`

- **Order** requirements â†’ MySQL-style (here: H2 `secondarydb`) via:
  - repositories in `com.aaqil.springboot2databases.order.*`
  - `@Transactional(transactionManager = "secondaryTransactionManager")`

This is the most **maintainable and optimized** approach because wiring is explicit and accidental cross-DB access is harder.

### 2) Dynamic at runtime (only if the requirement needs it)

If a requirement says â€œchoose DB based on a request/header/tenantâ€, you typically **do not** mix entities across DBs inside one JPA persistence unit.

In this repo, the endpoint below demonstrates **runtime DB choice** safely using `JdbcTemplate` with the two `DataSource`s:

- `GET /api/db/ping?db=PRIMARY`
- `GET /api/db/ping?db=SECONDARY`

For more complex dynamic routing, you can introduce a routing layer (and keep clear boundaries), but avoid XA / 2-phase commit unless you truly need distributed transactions.
