# Order Management System

## Overview

The Order Management System is a Spring Boot REST API application developed to manage customers and their orders. It demonstrates the use of Spring Boot, Spring Data JPA, MySQL, validation, exception handling, pagination, and sorting.

## Features

* Create Customer API
* Create Order API
* Customer-Order Relationship (One-to-Many)
* Pagination and Sorting for Orders
* Input Validation
* Global Exception Handling
* MySQL Database Integration
* Clean Layered Architecture

## Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Lombok
* Jakarta Validation

## Project Structure

```text
src/main/java/com/example/ordermanagement
│
├── controller
│   ├── CustomerController.java
│   └── OrderController.java
│
├── entity
│   ├── Customer.java
│   └── Order.java
│
├── repository
│   ├── CustomerRepository.java
│   └── OrderRepository.java
│
├── service
│   ├── CustomerService.java
│   └── OrderService.java
│
├── exception
│   └── GlobalExceptionHandler.java
│
└── OrderManagementApplication.java
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE order_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/order_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

## API Endpoints

### Create Customer

**POST** `/api/customers`

Request Body:

```json
{
  "name": "Jaya",
  "email": "jaya@gmail.com"
}
```

### Create Order

**POST** `/api/orders`

Request Body:

```json
{
  "productName": "Laptop",
  "quantity": 2,
  "price": 50000,
  "customer": {
    "id": 1
  }
}
```

### Get Orders with Pagination and Sorting

**GET**

```http
/api/orders?page=0&size=5&sortBy=id
```

## Validation Examples

### Invalid Customer

```json
{
  "name": "",
  "email": "abc"
}
```

### Invalid Order

```json
{
  "productName": "",
  "quantity": 0,
  "price": -100
}
```

## Running the Application

1. Clone the repository.
2. Open the project in IntelliJ IDEA or VS Code.
3. Configure MySQL and create the database.
4. Update database credentials in `application.properties`.
5. Run the application:

```bash
mvn spring-boot:run
```

6. Test APIs using Postman or Thunder Client.

## Assignment Objectives Covered

* Spring Boot REST APIs
* Entity Relationships
* Spring Data JPA
* MySQL Integration
* Pagination and Sorting
* Validation and Exception Handling
* Clean Code Practices
* Documentation

