\# Inventory Management System



A console-based Inventory Management System developed using Java

and MySQL. The application helps businesses manage products,

track inventory, record sales, and monitor revenue through a

menu-driven interface.



\## Features



\- View all available products

\- Add new products to the database

\- Update product stock quantities

\- Record sales transactions

\- Automatically update inventory after sales

\- View sales history

\- Calculate total sales revenue

\- Identify low-stock products

\- Handle invalid user inputs



\## Technologies Used



\- Java 21

\- MySQL

\- JDBC (Java Database Connectivity)

\- MySQL Connector/J

\- SQL



\## Project Structure



InventoryManagementSystem/

├── DatabaseConnection.java

├── InventoryManagement.java

├── database.sql

├── README.md

└── .gitignore



\## Database Design



The application uses two relational database tables:



\### Products Table



\- product\_id (Primary Key)

\- product\_name

\- category

\- price

\- stock\_quantity



\### Sales Table



\- sale\_id (Primary Key)

\- product\_id (Foreign Key)

\- quantity

\- total\_amount

\- sale\_date



\## Installation and Setup



1\. Install Java JDK 21 and MySQL Server.

2\. Download MySQL Connector/J.

3\. Clone or download this repository.

4\. Execute database.sql in MySQL to create the database.

5\. Configure your database connection settings.

6\. Place the MySQL Connector/J JAR file in the project folder.



Set your MySQL password as an environment variable in Windows CMD:



```cmd

set /p "DB\_PASSWORD=Enter MySQL password: "

```



Compile the Java files:



```cmd

javac -cp ".;mysql-connector-j-26.10.0.jar" DatabaseConnection.java InventoryManagement.java

```



Run the application:



```cmd

java -cp ".;mysql-connector-j-26.10.0.jar" InventoryManagement

```



\## Application Menu



1\. View All Products

2\. Add New Product

3\. Update Stock

4\. Record Sale

5\. View Sales History

6\. Total Revenue

7\. Low Stock Products

8\. Exit



\## Skills Demonstrated



\- Java Programming

\- Object-Oriented Programming

\- Relational Database Design

\- SQL Queries

\- JDBC Integration

\- Database Transactions

\- Exception Handling

\- Inventory Management

\- Backend Development



\## Future Enhancements



\- Graphical User Interface (GUI)

\- User authentication and role-based access

\- Product search and filtering

\- Sales analytics dashboard

\- Export sales reports



\## Author



Vallepu Manohar



Computer Science Student | Aspiring Software Engineer

