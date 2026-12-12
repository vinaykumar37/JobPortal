# Job Portal Management System

A Job Portal Management System built using Java 17, Spring Boot, Spring Web, Spring Data JPA, Spring Security, Validation and MySQL.

## Requirements
- JDK 17
- Eclipse with Spring Tools (STS)
- Maven
- MySQL 8+

## Database Setup
The application uses the database `payment_db`.

Set the `DB_PASSWORD` environment variable to your MySQL password. Never commit database credentials to GitHub.

## Run in Eclipse (STS)
1. Import the project as an Existing Maven Project.
2. Wait for Maven dependencies to download.
3. Open `JobPortalApplication.java`.
4. Right-click and select Run As → Spring Boot App.

Test URL: `http://localhost:9090/`

## Project Status
This is a starter project. Authentication, registration, login, job CRUD and application workflows need to be implemented and tested.