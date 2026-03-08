# 🛒 E-Commerce Backend – Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=java)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen?style=for-the-badge\&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=for-the-badge\&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge\&logo=apachemaven)

---

# 🚀 Overview

This project is a **Spring Boot backend for an E-Commerce system** supporting product management, cart checkout, and order processing.

The system allows users to browse products, add them to a cart, and place orders. The backend handles inventory updates, order creation, and product image uploads.

All APIs were tested using **Postman** and integrated with a **React frontend**.

---

# 🛠 Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Data JPA**
* **Hibernate**
* **MySQL**
* **Maven**
* **Postman (API Testing)**
* **React (Frontend integration)**

---

# ✅ Features Implemented

## 📦 Product Management

* Add new products
* Update existing products
* Delete products
* Get all products
* Get product by ID
* Search products by keyword

---

## 🖼 Image Upload

* Multipart image upload using `@RequestPart`
* Image metadata stored in database
* Proper content type handling
* Fixed **415 Unsupported Media Type errors**

---

## 🛒 Cart & Checkout Flow

* Add products to cart
* Checkout with customer details
* Order creation from cart items
* Multiple product purchase support

---

## 🧾 Order Management

* Generate unique order IDs
* Create orders with multiple order items
* DTO based request/response mapping
* Order response returned with item summary

Example response:

```
Order ID: ORD8A1F3C2B
Customer: Kranthi
Items:
 - HP Spectre x360 (Qty:1)
 - Lenovo Legion 5 (Qty:1)
```

---

## 📦 Inventory Management

* Automatic stock reduction on purchase
* Prevents inconsistent inventory state

---

## 🗄 Database Integration

* JPA entity relationships
* `BigDecimal` used for price precision
* Date handling with `LocalDate`
* Refactored primitives to wrapper types (`Integer`, `Boolean`)
* Fixed JSON deserialization issues

---

# 📂 Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── model
 │    └── dto
 └── resources
```

---

# 📡 API Endpoints

## Product APIs

### Get All Products

```
GET /api/product
```

### Get Product By ID

```
GET /api/product/{id}
```

### Search Products

```
GET /api/product/search?keyword={keyword}
```

### Add Product

```
POST /api/product
Content-Type: multipart/form-data
```

### Update Product

```
PUT /api/product/{id}
```

### Delete Product

```
DELETE /api/product/{id}
```

---

## Order APIs

### Place Order

```
POST /api/orders/place
```

Example Request:

```
{
  "customerName": "Kranthi",
  "email": "kranthij403@gmail.com",
  "items": [
    {
      "productId": 9,
      "quantity": 1
    },
    {
      "productId": 10,
      "quantity": 1
    }
  ]
}
```

---

# ⚙ Configuration

⚠ `application.properties` is ignored for security reasons.

Create your own file:

```
src/main/resources/application.properties
```

Example:

```
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# 🧠 What I Learned

* Handling multipart file uploads in Spring Boot
* DTO based API design
* Entity relationships with JPA
* Fixing content-type and deserialization errors
* Managing backend–frontend API contracts
* Preventing null crashes using wrapper types
* Implementing order processing logic

This project significantly improved my understanding of **backend architecture and REST API design**.

---

# 🔜 Upcoming Improvements

* Order history endpoint
* Authentication & authorization
* Pagination for product listing
* Input validation
* Payment gateway integration

---

# 📌 Status

🚧 **Actively improving and adding new backend features**

---

# 👨‍💻 Author

**Kranthi J**
