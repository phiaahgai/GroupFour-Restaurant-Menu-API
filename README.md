# Group 4 — Restaurant Menu API

A Spring Boot REST API project for the Group 4 assignment. The API is intended to manage restaurant menu categories and the menu items that belong to each category. This repository contains the shared project foundation and the components committed so far; it is not yet the completed API.

## Technology

- Java 21
- Spring Boot 4.2.1 (the version currently committed on the team's `main` branch)
- Maven 3.9.11 through the included Windows Maven launcher (`mvnw.cmd`)
- PostgreSQL 17
- pgAdmin 4 (optional graphical tool for managing PostgreSQL)

PostgreSQL is the database server. pgAdmin 4 is a graphical administration tool; the API connects directly to PostgreSQL and does not require pgAdmin to remain open.

## Prerequisites

1. Install a Java 21 JDK and confirm `java -version` reports Java 21.
2. Install PostgreSQL 17 and make sure its Windows service is running.
3. Create a database named `restaurant_menu_db` on `localhost`, port `5432`. If it already exists, do not create it again.
4. Open this repository's root folder in VS Code. The root folder should contain `pom.xml` and `mvnw.cmd`.

## Database setup

The project is configured for:

- Database: `restaurant_menu_db`
- Host and port: `localhost:5432`
- JDBC URL: `jdbc:postgresql://localhost:5432/restaurant_menu_db`
- Default username: `postgres`
- Password: supplied locally through the `DB_PASSWORD` environment variable

You have already created `restaurant_menu_db` on your development laptop. You do not need to create it again. For a fresh installation, use pgAdmin 4 to right-click **Databases**, choose **Create → Database**, enter `restaurant_menu_db`, and save. The optional script `sql/01-create-database.sql` can also be run once from pgAdmin's Query Tool while connected to the default `postgres` database. PostgreSQL does not support `CREATE DATABASE IF NOT EXISTS`; do not run the script if the database already exists.

## Configure the database password and run on Windows

The included `RUN-API-WINDOWS.ps1` script:

- selects the Microsoft JDK 21 installation used during this setup when it is present (otherwise it checks the active Java version);
- sets the local PostgreSQL URL and username for the current terminal session;
- asks for the PostgreSQL password using a hidden secure prompt; and
- starts the application with the included Maven launcher.

In the VS Code PowerShell terminal, from the repository root, run:

```powershell
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass -Force
.\RUN-API-WINDOWS.ps1
```

The password is not saved in the project files. Do not add a real database password to `application.properties`, source code, or a Git commit.

To compile and run the automated tests separately, use:

```powershell
.\mvnw.cmd clean test
```

The first Maven run may download Maven and dependencies, so an internet connection is required.

## Health endpoints

After the application starts, open these URLs in a browser or API client:

- `http://localhost:8080/api/health` — confirms the API is running.
- `http://localhost:8080/api/health/database` — checks the PostgreSQL connection and reports the connected database name.

A successful database check returns a response similar to:

```json
{
  "database": "restaurant_menu_db",
  "status": "connected"
}
```

## Project structure

Java source code belongs under `src/main/java/com/group4/restaurantmenu/`:

- `controller/` — REST controllers
- `entity/` — JPA entities
- `repository/` — Spring Data repositories
- `service/` — business logic
- `dto/` — request and response DTOs
- `exception/` — exception handling
- `config/` — shared configuration

See `docs/PROJECT-REQUIREMENTS.md` for the assignment requirements and `docs/TEAM-RESPONSIBILITIES.md` for the team's assigned responsibilities.

## Current implementation status

In the `main`-branch snapshot used to prepare this package, the `Category` entity and the two health endpoints are present. The remaining entities, repositories, services, validation, exception handling, and CRUD endpoints should be added by the assigned team members and reviewed against the shared GitHub branch. Do not assume an endpoint is available until its controller has been added and tested.
