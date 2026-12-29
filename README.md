# Inventory Management System

A console-based Inventory Management System developed using Java and MySQL. The application manages products, tracks inventory, records sales, and monitors revenue through a menu-driven interface.

## Features

- View all available products
- Add new products
- Update stock quantities
- Record sales transactions
- Automatically update inventory after sales
- View sales history
- Calculate total sales revenue
- Identify low-stock products

## Technologies Used

- Java 21
- MySQL
- JDBC
- MySQL Connector/J
- SQL

## Project Structure

```text
inventory-management-system/
├── DatabaseConnection.java
├── InventoryManagement.java
├── database.sql
├── README.md
└── .gitignore
```

## Database Design

### Products Table

| Column | Description |
|---|---|
| product_id | Primary Key |
| product_name | Product Name |
| category | Product Category |
| price | Product Price |
| stock_quantity | Available Stock |

### Sales Table

| Column | Description |
|---|---|
| sale_id | Primary Key |
| product_id | Foreign Key |
| quantity | Quantity Sold |
| total_amount | Total Sale Amount |
| sale_date | Transaction Date |

## Installation and Setup

1. Install Java JDK 21 and MySQL Server.
2. Download MySQL Connector/J.
3. Clone this repository.
4. Execute database.sql in MySQL once to initialize the database.
5. Place the MySQL Connector/J JAR file in the project folder.
6. Configure the database password using an environment variable.

### Clone Repository

```bash
git clone https://github.com/manoharvallepu/inventory-management-system.git
cd inventory-management-system
```

### Configure Database Password (Windows CMD)

```cmd
set /p "DB_PASSWORD=Enter MySQL password: "
```

### Compile

```cmd
javac -cp ".;mysql-connector-j-26.10.0.jar" DatabaseConnection.java InventoryManagement.java
```

### Run

```cmd
java -cp ".;mysql-connector-j-26.10.0.jar" InventoryManagement
```

## Application Menu

1. View All Products
2. Add New Product
3. Update Stock
4. Record Sale
5. View Sales History
6. Total Revenue
7. Low Stock Products
8. Exit

## Skills Demonstrated

- Java Programming
- Object-Oriented Programming
- Relational Database Design
- SQL Queries
- JDBC Integration
- Exception Handling
- Backend Development

## Future Enhancements

- Graphical User Interface
- User Authentication
- Product Search and Filtering
- Sales Analytics Dashboard
- Export Sales Reports

## Author

**Vallepu Manohar**

Computer Science Student | Aspiring Software Engineer

[GitHub Profile](https://github.com/manoharvallepu)

## Application Screenshots

### Main Menu

![Main Menu](main-menu.png)

### Product Inventory

![Product Inventory](product-inventory.png?v=2)

### Sales History

![Sales History](sales-history.png)

### Total Revenue

![Total Revenue](total-revenue.png)
