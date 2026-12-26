# Employee Management System

Spring Boot REST API for managing employee records with MySQL, combining `JdbcTemplate` for CRUD operations and Spring Data JPA for custom query methods.

## Tech Stack

- Java 21
- Spring Boot 4.1.1
- Spring Web, Spring Data JDBC, Spring Data JPA
- MySQL

## Setup

1. Ensure MySQL is running on `localhost:3306`.
2. Set your MySQL password as an environment variable (or update `src/main/resources/application.properties` locally):

   ```powershell
   $env:DB_PASSWORD="your_mysql_password"
   ```

3. Run the application:

   ```powershell
   ./mvnw spring-boot:run
   ```

   The database (`employee_management`) and `employees` table are created automatically on startup.

## API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Add a new employee |
| PUT | `/employees/{id}` | Update an existing employee |
| DELETE | `/employees/{id}` | Delete an employee |
| GET | `/employees/department/{department}` | Find employees by department |
| GET | `/employees/name/{name}` | Find employees by name |
| GET | `/employees/salary-greater-than/{salary}` | Find employees with salary above a threshold |

### Sample Request Body (`POST` / `PUT`)

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "department": "Engineering",
  "salary": 65000.0
}
```
