🛒 ShopNexus

ShopNexus is a Spring Boot–based e-commerce backend that provides secure JWT authentication, role-based authorization,Redis caching support, and
a modular feature-driven architecture.

📁 Project Structure

The project follows a feature-based modular structure for better scalability and maintainability.

ShopNexus
├── src/main/java/com/ecom/ShopNexus
│   ├── cart                  # Cart management module
│   ├── common.exception      # Global exception handling
│   ├── config                # App configuration
│   ├── order                 # Order management module
│   ├── product               # Product management module
│   ├── security.config       # Spring Security & JWT setup
│   ├── user                  # User & authentication module
│   └── ShopNexusApplication  # Main entry point
│
├── src/main/resources
│   ├── static
│   ├── templates
│   └── application.properties
│
├── Dockerfile
└── pom.xml
🧩 Module Overview

User Module

Registration & login

JWT token generation

Role management

Product Module

CRUD operations

Pagination support

Redis caching (configurable)

Cart Module

Add/remove/update items

View cart

Order Module

Place orders

Order history

Security

JWT authentication

Role-based authorization

Spring Security filters

Exception Handling

Global exception handler

Consistent API error responses

⚙️ How to Run
Prerequisites

Java 17+

Maven

MySQL

Redis (optional)

1. Create Database
CREATE DATABASE shopnexus_db;
2. Update application.properties

Ensure credentials match your local setup.

3. Run the App
mvn clean install
mvn spring-boot:run

App runs at:

http://localhost:9091
🐳 Docker Support
docker build -t shopnexus .
docker run -p 9091:9091 shopnexus
