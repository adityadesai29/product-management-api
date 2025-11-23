# 🛒 Product Management API — Spring Boot, Hibernate, RESTful Backend

## 📌 Overview
This project is an **enterprise-grade Product Management REST API** built with **Spring Boot** and **Hibernate ORM**.  
It follows a **layered architecture** with clean separation of concerns, featuring:
- **CRUD operations** with validation
- **DTO projections** for optimized responses
- **Pagination, filtering, and sorting** for scalable data handling
- **Aggregate analytics** (count, average, cheapest product)
- **Custom exception handling** for robust error management  

Designed to highlight **Java backend development skills**, this project demonstrates **real-world API features** and **enterprise-ready architecture** for recruiter and industry use cases.

---

## 🧱 Tech Stack
- **Java 17**
- **Spring Boot**
- **Hibernate ORM**
- **RESTful APIs**
- **MySQL** 
- **Maven**

---

## 📂 Project Structure

src/main/java/com/tka
 ├── controller/      # REST endpoints (API layer)
 ├── service/         # Business logic (Service layer)
 ├── dao/             # Database operations (Data Access layer)
 ├── entity/          # JPA models (Persistence layer)
 ├── dto/             # Projection responses (Data Transfer Objects)
 ├── utility/         # Validation & business rules (Helper layer)
 └── exceptions/      # Custom error handling (Exception layer)
 
---

## 🚀 Features
- ✅ CRUD operations with validation  
- ✅ DTO projections (name + price)  
- ✅ Filtering by category, price, quantity  
- ✅ Pagination & sorting  
- ✅ Aggregate analytics (count, average, cheapest product)  
- ✅ Bulk updates & deletes  
- ✅ Exception handling with custom messages  

---

## 📮 API Endpoints

| Method | Endpoint                             | Description |
|--------|----------                            |-------------|
| POST   | `/api/products`                      | Add product |
| GET    | `/api/products/{id}`                 | Get product by ID |
| PUT    | `/api/products/{id}`                 | Update product |
| DELETE | `/api/products/{id}`                 | Delete product |
| GET    | `/api/products/count`                | Total product count |
| GET    | `/api/products/name-price`           | Projection: name + price |
| GET    | `/api/products/by-category-min-price`| Filter by category & min price |
| GET    | `/api/products/pagination`           | Paginated products |
| GET    | `/api/products/avg-price`            | Average price |


## 🙋‍♂️ Author
**Aditya Desai** — Backend-focused Java Full Stack Developer  
Passionate about scalable architecture, DTO design, and enterprise-grade API development.



