# Inventory Management System

A Java-based Inventory Management System developed using JDBC and MySQL. The application manages products, inventory stock, and customer orders while demonstrating core Java, JDBC, SQL, and layered architecture concepts.

---

## 🚀 Features

- Add Products
- View Products
- Search Products
- Inventory Stock Management
- Place Orders
- Order History Tracking
- Automatic Stock Reduction
- Low Stock Alerts
- Batch Insert for Order Items
- MySQL Database Integration using JDBC

---

## 🛠 Technologies Used

- Java
- JDBC
- MySQL
- SQL
- Eclipse IDE / IntelliJ IDEA
- Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```text
src/
│
├── dao/
│   ├── ProductDAO.java
│   ├── InventoryDAO.java
│   └── OrderDAO.java
│
├── model/
│   ├── Product.java
│   └── OrderItem.java
│
├── service/
│   ├── InventoryService.java
│   └── OrderService.java
│
├── util/
│   └── DBConnection.java
│
└── Main.java
```

---

## 🗄 Database Schema

### Products Table

```sql
CREATE TABLE products(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DOUBLE
);
```

### Inventory Table

```sql
CREATE TABLE inventory(
    product_id INT PRIMARY KEY,
    quantity INT,
    FOREIGN KEY(product_id) REFERENCES products(id)
);
```

### Orders Table

```sql
CREATE TABLE orders(
    id INT PRIMARY KEY AUTO_INCREMENT,
    total DOUBLE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Order Items Table

```sql
CREATE TABLE order_items(
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    product_id INT,
    quantity INT,
    price DOUBLE,

    FOREIGN KEY(order_id)
    REFERENCES orders(id),

    FOREIGN KEY(product_id)
    REFERENCES products(id)
);
```

---

## 🔗 Entity Relationships

### Products ↔ Inventory

```text
Products (1) -------- (1) Inventory
```

Each product has exactly one inventory record.

### Orders ↔ Order Items

```text
Orders (1) -------- (Many) Order_Items
```

One order can contain multiple products.

### Products ↔ Order Items

```text
Products (1) -------- (Many) Order_Items
```

A product can appear in multiple orders.

---

## 🏗 Architecture

```text
+-------------------+
| Presentation Layer|
|     Main.java     |
+---------+---------+
          |
          v
+-------------------+
|   Service Layer   |
| OrderService      |
| InventoryService  |
+---------+---------+
          |
          v
+-------------------+
|     DAO Layer     |
| ProductDAO        |
| InventoryDAO      |
| OrderDAO          |
+---------+---------+
          |
          v
+-------------------+
|   MySQL Database  |
+-------------------+
```

---

## ⚙ Workflow

### Place Order

1. User selects products and quantities.
2. OrderService calculates the total amount.
3. A new order is inserted into the Orders table.
4. Generated Order ID is retrieved.
5. InventoryService checks stock availability.
6. Stock is reduced in Inventory table.
7. Order items are inserted into Order_Items table.
8. Low stock alert is generated if stock falls below threshold.

---

## 📚 JDBC Concepts Implemented

- JDBC Connection Management
- DriverManager
- Connection
- Statement
- PreparedStatement
- ResultSet
- Batch Processing
- Auto Increment Keys
- getGeneratedKeys()
- CRUD Operations
- Foreign Keys
- SQL Joins
- Layered Architecture

---
## 🎯 Learning Outcomes

This project helped in understanding:

- JDBC Fundamentals
- SQL Queries
- Relational Database Design
- Foreign Key Relationships
- Batch Processing
- Layered Architecture
- Object-Oriented Programming
- Backend Development Concepts


Java | JDBC | SQL | Backend Development
