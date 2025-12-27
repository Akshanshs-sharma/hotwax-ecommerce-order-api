# Hotwax E-commerce Order API

This project is a Spring Boot based RESTful API developed as part of the **Hotwax Systems assignment**.  
It implements CRUD operations for managing e-commerce orders and order items using Java, Spring Boot, and MySQL.

---

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Maven

---

## Features

- Create a new order for an existing customer
- Retrieve complete order details (customer, addresses, items)
- Update order shipping and billing addresses
- Delete an order along with its items
- Add, update, and delete order items
- Input validation and proper HTTP status codes

---

## API Endpoints

| Method | Endpoint | Description |
|------|---------|------------|
| POST | /orders | Create a new order |
| GET | /orders/{orderId} | Retrieve order details |
| PUT | /orders/{orderId} | Update order addresses |
| DELETE | /orders/{orderId} | Delete an order |
| POST | /orders/{orderId}/items | Add item to order |
| PUT | /orders/{orderId}/items/{itemSeqId} | Update order item |
| DELETE | /orders/{orderId}/items/{itemSeqId} | Delete order item |

---

## How to Run the Project

1. Clone the repository
2. Configure MySQL database details in `application.properties`
3. Run the Spring Boot application
4. Test APIs using Postman

---

## Author

Akshansh Sharma
