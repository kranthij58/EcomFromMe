# 🛒 E-Commerce Backend – Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=java)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen?style=for-the-badge\&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=for-the-badge\&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge\&logo=apachemaven)

---

## 🚀 Overview

This project is a **Spring Boot backend application** for an e-commerce system focused on product management.

It includes product CRUD operations, search functionality, multipart image upload support, and database integration using JPA & MySQL.

The backend was tested using **Postman** and integrated with an existing frontend for validation.

---

## 🛠 Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Postman (API Testing)

---

## ✅ Features Implemented

### 📦 Product Management

* Add new products
* Update existing products
* Delete products
* Get all products
* Get product by ID

### 🔍 Search Functionality

* Search products using keyword
* Query parameter based filtering

### 🖼 Image Upload

* Multipart file upload using `@RequestPart`
* Stores image metadata
* Proper media type handling (resolved 415 errors)

### 🗄 Database Integration

* JPA entity mapping
* BigDecimal for price precision
* Date formatting alignment
* Refactored primitive types to wrapper classes (`Integer`, `Boolean`) to prevent null crashes
* Fixed JSON deserialization issues

### 🧪 Testing

* Fully tested using Postman
* Integrated with frontend for validation
* Resolved:

    * 415 Unsupported Media Type errors
    * Null-to-primitive mapping issues
    * URL mapping mismatches
    * Date format inconsistencies

---

## 📂 Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── model
 └── resources
```

---

## 📡 API Endpoints Documentation

### 🔹 Get All Products

```
GET /api/product
```

### 🔹 Get Product By ID

```
GET /api/product/{id}
```

### 🔹 Search Products

```
GET /api/product/search?keyword={keyword}
```

### 🔹 Add Product (With Image Upload)

```
POST /api/product
Content-Type: multipart/form-data
```

**Form Data Fields:**

* `product` → JSON object
* `imageFile` → Image file

### 🔹 Update Product

```
PUT /api/product/{id}
```

### 🔹 Delete Product

```
DELETE /api/product/{id}
```

---

## ⚙ Configuration

⚠ `application.properties` is intentionally ignored for security reasons.

Create your own file at:

```
src/main/resources/application.properties
```

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 🧠 What I Learned

* Proper use of `@RequestPart` vs `@RequestBody`
* Handling multipart file uploads in Spring Boot
* Why primitive types (`int`, `boolean`) fail with NULL values
* Importance of wrapper classes in JPA
* Debugging content-type issues
* Ensuring frontend-backend API contract alignment
* Managing date format mismatches between HTML and backend

This project strengthened my understanding of backend system design and API precision.

---

## 🔜 Upcoming Features

In the next few days, I plan to add:

* 🛍 Order management system
* 🧾 Order history tracking
* 📦 Inventory auto-update on purchase
* 🔐 Basic authentication layer
* 🛒 Cart functionality (backend logic)
* Validation improvements

---

## 📌 Status

Backend development in progress.
Continuously improving architecture and adding new features.

---

## 👨‍💻 Author

**Kranthi J**
