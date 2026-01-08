# SpringBoot2Databases

Modern **Spring Boot 3 (Java 17+ (21 recommended))** example showing an **optimized, non-legacy** way to connect a single Spring Boot app to **two databases (two embedded H2 datasources) using:

- Two `DataSource` beans (HikariCP)
- Two JPA `EntityManagerFactory` beans
- Two `PlatformTransactionManager` beans
- Separate Flyway migrations per DB

See:
- `RUNNING.md` for step-by-step run instructions
- `FLOW.md` for the application flow/architecture


## Quick start

- Start DBs: docker compose up -d`n- Run app: ./mvnw spring-boot:run (Windows: mvnw.cmd spring-boot:run)


