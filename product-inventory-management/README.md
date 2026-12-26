# Product Inventory Management System

Spring Boot REST API for managing product inventory with MySQL, using `JdbcTemplate` for CRUD and stock updates and Spring Data JPA for search and filter queries.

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

   The database (`product_inventory`) and `products` table are created automatically on startup.

## API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get product by ID |
| POST | `/products` | Add a new product |
| PUT | `/products/{id}` | Update an existing product |
| PATCH | `/products/{id}/stock/{quantity}` | Update stock quantity |
| DELETE | `/products/{id}` | Delete a product |
| GET | `/products/category/{category}` | Find products by category |
| GET | `/products/name/{name}` | Search products by name |
| GET | `/products/low-stock/{threshold}` | Find products with quantity below threshold |
| GET | `/products/price-less-than/{price}` | Find products up to a given price |

### Sample Request Body (`POST` / `PUT`)

```json
{
  "name": "Wireless Mouse",
  "category": "Electronics",
  "quantity": 25,
  "price": 799.0
}
```
