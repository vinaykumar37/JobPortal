# Job Portal Management System
Starter backend project using Java 17, Spring Boot, Spring Web, Spring Data JPA, Spring Security, Validation and MySQL.

## Requirements
- JDK 17
- Eclipse with Spring Tools or Maven support
- MySQL 8+

## Database setup
The application uses database `jobportal_db`. Set the `DB_PASSWORD` environment variable to your MySQL password. Never commit credentials to GitHub.

## Run in Eclipse
Import as an Existing Maven Project, wait for Maven dependencies to download, then right-click `JobPortalApplication.java` > Run As > Spring Boot App.

Test `GET http://localhost:8080/`.

## Project status
This is a starter scaffold. Authentication, authorization rules, registration/login, job CRUD and application workflows still need to be implemented and tested.
