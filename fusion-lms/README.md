# Fusion LMS — Spring Boot Application

Run instructions:

1. Ensure MySQL is running and create database `lms_db` (or change url in application.properties).
   `CREATE DATABASE lms_db;`
2. Update username/password in src/main/resources/application.properties if needed.
3. Build and run:
   `mvn clean package`
   `mvn spring-boot:run`
4. First create an ADMIN using POST /api/employees/create with roleName "ADMIN".
5. After admin exists, use header `adminEmail` when calling /api/employees/add-faculty or /add-student.
