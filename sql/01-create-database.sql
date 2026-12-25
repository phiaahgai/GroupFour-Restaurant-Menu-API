/* Run this script in SQL Server Management Studio (SSMS). */
IF DB_ID(N'restaurant_menu_db') IS NULL
BEGIN
    CREATE DATABASE restaurant_menu_db;
END;
GO

SELECT name AS database_name
FROM sys.databases
WHERE name = N'restaurant_menu_db';
GO
