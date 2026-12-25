# Group 4 — Restaurant Menu API

Spring Boot starter project for the Group 4 assignment. The API will manage restaurant menu categories and the menu items that belong to each category. This ZIP contains the shared project foundation and SQL Server connection setup; it is **not yet the completed API**. Each member should add their assigned component in the shared package structure.

## Technology

- Java 17 or newer
- Spring Boot 4.2.1
- Maven
- Microsoft SQL Server Database Engine
- SQL Server Management Studio (SSMS) 22 for database administration
- Microsoft JDBC Driver 13.6.3

SSMS is the management application. The SQL Server Database Engine must also be installed and running.

## 1. Open the project

1. Extract the ZIP file.
2. Open the extracted `GroupFour_Restaurant_Menu_API` folder in VS Code.
3. Make sure the folder you opened contains `pom.xml` and `mvnw.cmd` at its top level.

## 2. Create the database

1. Open SSMS and connect to your SQL Server Database Engine.
2. Open `sql/01-create-database.sql` in a new query window.
3. Execute the script. It creates `restaurant_menu_db` if it does not already exist.

## 3. Configure the connection

The default connection in `src/main/resources/application.properties` assumes:

- SQL Server is on `localhost` and listening on TCP port `1433`.
- SQL Server Authentication is enabled.
- The SQL login is `sa`.

Set your actual SQL Server credentials in the PowerShell terminal before starting the app. Replace the examples with the username and password configured on your SQL Server:

```powershell
$env:DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=restaurant_menu_db;encrypt=true;trustServerCertificate=true"
$env:DB_USERNAME = "sa"
$env:DB_PASSWORD = "YOUR_SQL_SERVER_PASSWORD"
```

If you use a named instance such as `SQLEXPRESS`, the URL may instead look like this (use the exact instance name shown in SSMS):

```text
jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=restaurant_menu_db;encrypt=true;trustServerCertificate=true
```

If your SQL Server uses a different host or TCP port, change `DB_URL` accordingly. `trustServerCertificate=true` is included for local development; do not use it as a production security setting.

## 4. Compile the project

In the VS Code terminal, make sure the current directory is the folder containing `pom.xml`, then run:

```powershell
.\mvnw.cmd -U clean compile
```

The included Windows Maven bootstrap script uses an existing Maven installation if available. Otherwise, it downloads Maven 3.9.11 into your user profile. Internet access is needed for the first run and to download project dependencies.

## 5. Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

When the application starts, test these URLs in a browser:

- `http://localhost:8080/api/health` — confirms the API is running.
- `http://localhost:8080/api/health/database` — confirms the application can query SQL Server.

The database check should return `"status":"connected"` and the database name. If the application fails during startup, check that the SQL Server Database Engine is running and the connection details are correct.

## 6. Team package structure

All Java code belongs under `src/main/java/com/group4/restaurantmenu/`:

- `controller/` — REST controllers
- `entity/` — JPA entities
- `repository/` — Spring Data repositories
- `service/` — business logic
- `dto/` — request/response DTOs
- `exception/` — exception handling
- `config/` — shared configuration

See `docs/PROJECT-REQUIREMENTS.md` and `docs/TEAM-RESPONSIBILITIES.md` for the assignment requirements and official division of work.

## Notes

- The group assignment defines a `Category` with `id`, `name`, and `description` fields.
- It defines a `MenuItem` with `id`, `name`, `description`, `price`, `available`, and `category` fields.
- One Category can have many MenuItems. `MenuItem` owns the `@ManyToOne` relationship.
- Hibernate is configured with `ddl-auto=update`, so after the entity classes are added, Hibernate can create/update the corresponding tables when the application connects to the database.
- Never commit your real database password to GitHub.
