# Student Management System

A **Student Management System** developed using **Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL**. This REST API application performs CRUD operations for managing student records.

## Features

* Add a new student
* View all students
* View a student by ID
* Update student details
* Delete a student
* Input validation
* Exception handling
* MySQL database integration
* RESTful API architecture

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Postman

## Project Structure

```text
src/
 ├── main/
 │   ├── java/
 │   │   ├── controller/
 │   │   ├── service/
 │   │   ├── repository/
 │   │   ├── model/
 │   │   └── exception/
 │   └── resources/
 │       └── application.properties
 └── test/
```

## API Endpoints

| Method | Endpoint         | Description            |
| ------ | ---------------- | ---------------------- |
| GET    | `/students`      | Get all students       |
| GET    | `/students/{id}` | Get student by ID      |
| POST   | `/students`      | Add a new student      |
| PUT    | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student       |

## Database

Create a MySQL database and configure the connection in `application.properties`.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Running the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Configure MySQL.
4. Run the Spring Boot application.
5. Test the APIs using Postman.

## Author

**Aitha Sai Kumar Reddy**
