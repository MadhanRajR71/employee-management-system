# Employee Management System

## Project Overview

The Employee Management System is a backend application developed using Java and Spring Boot to manage employee information efficiently. It provides REST APIs to perform CRUD operations and stores employee records in a MySQL database.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- REST API
- Maven
- Postman

## Features

- Add new employee records
- Retrieve all employees
- Retrieve employee details by ID
- Update employee information
- Delete employee records
- Input validation
- Global exception handling
- Custom exception handling

## Project Architecture

Controller → Service → Repository → MySQL Database

- **Controller:** Handles incoming REST API requests.
- **Service:** Contains business logic.
- **Repository:** Communicates with the database.
- **MySQL:** Stores employee information.

## REST API Endpoints

| HTTP Method | Endpoint              | Description        |
| ----------- | --------------------- | ------------------ |
| POST        | `/api/employees`      | Add employee       |
| GET         | `/api/employees`      | Get all employees  |
| GET         | `/api/employees/{id}` | Get employee by ID |
| PUT         | `/api/employees/{id}` | Update employee    |
| DELETE      | `/api/employees/{id}` | Delete employee    |

## Database Configuration

Create a MySQL database named `emplo_db`.

Configure your database URL, username and password using environment variables. Do not expose database credentials in the repository.

## How to Run the Project

1. Clone this repository.
2. Open the project in VS Code.
3. Configure your MySQL database connection.
4. Run the following command:

```bash
.\mvnw.cmd spring-boot:run
```

5. Open Postman and test the REST API endpoints.

## API Testing

All REST API operations were tested using Postman.

## Author

Madhan Raj R
