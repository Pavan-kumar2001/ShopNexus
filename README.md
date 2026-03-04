# 🛒 ShopNexus — E-commerce Backend (Spring Boot)

This project is a **ShopNexus E-commerce Backend** built using Spring Boot. It provides secure JWT authentication, role-based authorization, Redis caching support, and RESTful APIs for managing users, products, carts, and orders.

---

## 📋 Prerequisites

* Java 17 or higher
* Maven
* MySQL
* Redis (optional but recommended)
* Docker (optional)

---

## ⚙️ Setup

### 🔹 Clone the Repository

Open Command Prompt and run:

```bash
git clone https://github.com/your-username/shopnexus.git
cd shopnexus
```

---

### 🔹 Configure the Database

The project uses **MySQL**. Update `src/main/resources/application.properties` if needed.

**Default configuration:**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shopnexus_db
spring.datasource.username=root
spring.datasource.password=system
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

server.port=9091
```

---

### 🔹 Configure Redis (Optional)

Caching is currently disabled.

```properties
spring.cache.type=none
spring.data.redis.host=localhost
spring.data.redis.port=6379
```

✅ To enable caching:

```properties
spring.cache.type=redis
```

Make sure Redis server is running.

---

## ▶️ Build and Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

The backend server will start on:

```
http://localhost:9091
```

---

## 🔐 Authentication

ShopNexus uses **JWT-based authentication**.

**Flow:**

1. User registers
2. User logs in
3. Server returns JWT token
4. Client sends token in header:

```
Authorization: Bearer <token>
```

---

## 📦 API Modules

### 👤 User APIs

* Register user
* Login user
* Role management

### 🛍️ Product APIs

* Create product
* Update product
* Delete product
* List products (with pagination)

### 🛒 Cart APIs

* Add to cart
* Update cart
* Remove from cart
* View cart

### 📦 Order APIs

* Place order
* View orders
* Order history

---

## 🐳 Docker Support

### Build Image

```bash
docker build -t shopnexus .
```

### Run Container

```bash
docker run -p 9091:9091 shopnexus
```

---

## 📁 Project Structure

```
src/main/java/com/ecom/ShopNexus
├── cart
├── common.exception
├── config
├── order
├── product
├── security.config
├── user
└── ShopNexusApplication
```

---

## 🚀 Usage

* Secure login with JWT
* Manage products
* Manage cart
* Place orders
* Optimized product listing with Redis (when enabled)

---

## 🚧 Future Enhancements

* Payment gateway integration
* Email notifications
* Elasticsearch product search
* Admin dashboard
* Kubernetes deployment

---
