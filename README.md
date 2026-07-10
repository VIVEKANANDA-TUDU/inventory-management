# Inventory Management System

This is a backend project I built to learn Spring Boot. It's a REST API for managing
products in an inventory - you can add products, put them into categories, track which
supplier they came from, and record stock coming in and going out.

I made this as one of my practice projects while learning Java backend development.

## What it does

- Add, view, update and delete products (basic CRUD)
- Group products under categories
- Keep track of suppliers
- Record stock movements (stock in / stock out)
- When you record a stock in or out, the product quantity updates automatically
- You can't take out more stock than what's available - it gives an error
- Check which products are low on stock

## Tech I used

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Lombok
- Maven

## How the code is organized

I followed the normal layered structure:

- Controller - handles the API requests
- Service - has the actual logic
- Repository - talks to the database
- Entity - the classes that map to database tables

## Tables

- Product - the main item
- Category - one category can have many products
- Supplier - one supplier can have many products
- StockTransaction - records each stock in/out for a product

## How to run it

1. Clone the repo:
   ```
   git clone https://github.com/VIVEKANANDA-TUDU/inventory-management.git
   ```

2. Make a database in MySQL:
   ```sql
   CREATE DATABASE inventory_db;
   ```

3. Open `src/main/resources/application.properties` and put your own MySQL
   username and password:
   ```
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. Run the project (from IntelliJ or the terminal):
   ```
   mvn spring-boot:run
   ```

It runs on http://localhost:8080

## API endpoints

### Products
- POST `/api/products` - add a product
- GET `/api/products` - get all products
- GET `/api/products/{id}` - get one product
- PUT `/api/products/{id}` - update a product
- DELETE `/api/products/{id}` - delete a product
- GET `/api/products/low-stock?threshold=10` - products below a quantity

### Categories
- POST `/api/categories`
- GET `/api/categories`
- GET `/api/categories/{id}`
- PUT `/api/categories/{id}`
- DELETE `/api/categories/{id}`

### Suppliers
- POST `/api/suppliers`
- GET `/api/suppliers`
- GET `/api/suppliers/{id}`
- PUT `/api/suppliers/{id}`
- DELETE `/api/suppliers/{id}`

### Stock transactions
- POST `/api/transactions/product/{productId}` - record stock in/out
- GET `/api/transactions/product/{productId}` - transactions of a product
- GET `/api/transactions` - all transactions

## Example - adding a product

```json
POST /api/products
{
    "name": "Laptop",
    "description": "Dell Inspiron 15",
    "price": 55000.00,
    "quantity": 10,
    "category": { "id": 1 },
    "supplier": { "id": 1 }
}
```

## Example - recording stock in

```json
POST /api/transactions/product/1
{
    "type": "STOCK_IN",
    "quantity": 20,
    "note": "New shipment"
}
```

## Things I want to add later

- Login / security (JWT)
- Pagination
- Some tests

