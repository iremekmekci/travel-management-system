# Travel Management Portal

A Java Spring Boot web application for managing bus fleet operations, travel schedules, and passengers.

## Features

- User registration and login
- Role-based access control (ADMIN and USER)
- Bus, passenger, and travel management
- Layered application structure (Controller, Service, Repository)
- DTO and Mapper classes
- PostgreSQL persistence with Spring Data JPA and Hibernate
- Thymeleaf-based web interface
- Optional demo data seeding

## Technology Stack

- Java 21
- Spring Boot 3.5.0
- Spring Security
- Spring Data JPA / Hibernate
- PostgreSQL
- Gradle
- Thymeleaf

## Requirements

- JDK 21
- PostgreSQL
- A database created for the application (default: `cr26`)

## Configuration

The application reads database credentials from environment variables. Set these before running:

- `DB_URL` (optional; default: `jdbc:postgresql://localhost:5432/cr26`)
- `DB_USERNAME` (optional; default: `postgres`)
- `DB_PASSWORD` (required for your local PostgreSQL setup)

Optional demo accounts can be seeded by setting:

- `APP_SEED_ADMIN_PASSWORD`
- `APP_SEED_USER_PASSWORD`

If these two variables are not set, the application will not create the corresponding demo accounts. Users can still register through the registration page.

Do not commit real passwords, API keys, or local environment files to the repository.

## Run the Application

On Windows:

```bash
set DB_PASSWORD=your_local_database_password
set APP_SEED_ADMIN_PASSWORD=choose_a_strong_admin_password
set APP_SEED_USER_PASSWORD=choose_a_strong_user_password
gradlew.bat bootRun
```

On macOS/Linux:

```bash
export DB_PASSWORD='your_local_database_password'
export APP_SEED_ADMIN_PASSWORD='choose_a_strong_admin_password'
export APP_SEED_USER_PASSWORD='choose_a_strong_user_password'
./gradlew bootRun
```

Then open `http://localhost:8080`.

## Notes

- The application expects PostgreSQL to be running and the configured database to exist.
- Uploaded runtime files are stored in the local `uploads/` directory and are intentionally excluded from version control.
- This repository contains source code and build configuration; IDE settings, compiled output, and local cache files are excluded.
