# Courier-Logistic-Tracking-System
Java Spring Boot-based Courier Logistics Tracking System with REST APIs, Hibernate, JPA entity relationships, and MySQL.

# 🚚 Courier Logistic Tracking System

A backend application developed using **Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL** to manage courier shipments and track their delivery status.

## 🚀 Features

- Customer Management
- Shipment Management
- Delivery Agent Management
- Warehouse Management
- Payment and Package Management
- Shipment Status Tracking
- Tracking History Management
- Pagination and Sorting
- RESTful API Integration

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Postman

## 🔗 Entity Relationships

- One-to-One: Shipment and Payment
- One-to-One: Shipment and Package
- One-to-Many: Customer and Shipments
- Many-to-One: Shipment and Delivery Agent
- Many-to-One: Shipment and Warehouse
- Many-to-One: Tracking History and Shipment

## 📦 Shipment Status

`ORDER_RECEIVED` → `PICKED_UP` → `SHIPPED` → `ARRIVED_AT_WAREHOUSE` → `DESPATCH` → `OUT_FOR_DELIVERY` → `DELIVERED`

Additional status: `CANCELLED`

## ⚙️ How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/anishmohanty03/Courier-Logistic-Tracking-System.git
   ```

2. Import the project into Eclipse or IntelliJ IDEA.
3. Create a MySQL database.
4. Configure database credentials in `application.properties`.
5. Run the Spring Boot application.
6. Test the REST APIs using Postman.

## 👨‍💻 Author

**Anish Mohanty**

GitHub: [anishmohanty03](https://github.com/anishmohanty03)
