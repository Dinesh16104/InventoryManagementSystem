Inventory Management System
Overview

The Inventory Management System is a Java-based backend application developed using JDBC and MySQL. It helps manage products, inventory stock levels, and customer orders. The system follows a layered architecture using Model, DAO, Service, and Presentation layers.

**Features**
Add and manage products
View available products
Search products by ID
Track inventory stock
Place customer orders
Automatically reduce stock after order placement
Generate low stock alerts
Store order history
Manage multiple products within a single order
JDBC connectivity with MySQL database
Technologies Used
Java
JDBC
MySQL
SQL
Object-Oriented Programming (OOP)

Project Structure
src
│
├── model
│   ├── Product.java
│   └── OrderItem.java
│
├── dao
│   ├── ProductDAO.java
│   ├── InventoryDAO.java
│   └── OrderDAO.java
│
├── service
│   ├── InventoryService.java
│   └── OrderService.java
│
├── util
│   └── DataBaseConnection.java
│
└── Main.java
