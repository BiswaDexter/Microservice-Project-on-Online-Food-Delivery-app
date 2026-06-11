# Online Food Ordering System - Microservices Architecture

A comprehensive food ordering platform built using Spring Boot microservices architecture with API Gateway, JWT authentication, service discovery, inter-service communication via Feign clients, and centralized configuration.

## 📋 Table of Contents

- [Architecture Overview](#architecture-overview)
- [Services](#services)
- [Technology Stack](#technology-stack)
- [Service Communication](#service-communication)
- [Getting Started](#getting-started)
- [API Gateway](#api-gateway)
- [Authentication](#authentication)
- [API Endpoints](#api-endpoints)
- [Database Configuration](#database-configuration)

## 🏗️ Architecture Overview

```
                              ┌───────────────────────────────────┐
                              │      API Gateway (8080)           │
                              │  ApiGateway-Service-Application   │
                              └───────────────┬───────────────────┘
                                              │
                     ┌────────────────────────┼────────────────────────┐
                     │                        │                        │
                     ▼                        ▼                        ▼
          ┌─────────────────┐    ┌─────────────────────┐    ┌─────────────────┐
          │ Authentication  │    │    Eureka Server    │    │   All Backend   │
          │   Service       │    │       (8761)        │    │   Services      │
          │   (8086)        │    │Online-Food-Service  │    │ (8081-8085)     │
          └─────────────────┘    └─────────────────────┘    └─────────────────┘
                                              │
        ┌───────────────────────────┬─────────┴─────────┬───────────────────────┐
        │                           │                   │                       │
        ▼                           ▼                   ▼                       ▼
┌───────────────┐         ┌─────────────────┐ ┌─────────────────┐     ┌─────────────────┐
│   Customer    │         │   Restaurant    │ │     Order       │     │    Payment      │
│   Service     │◄────────│    Service      │◄│    Service      │────►│    Service      │
│   (8081)      │         │    (8083)       │ │    (8082)       │     │    (8085)       │
└───────────────┘         └─────────────────┘ └────────┬────────┘     └─────────────────┘
        ▲                                              │
        │                                              ▼
        │                                     ┌───────────────┐
        └─────────────────────────────────────│   Delivery    │
                                              │   Service     │
                                              │   (8084)      │
                                              └───────────────┘
```

## 🔧 Services

| Service | Port | Description |
|---------|------|-------------|
| **ApiGateway-Service-Application** | 8080 | Central API Gateway - single entry point |
| **Online-Food-Application-Service** | 8761 | Eureka Server for service discovery |
| **Customer-Application-Service** | 8081 | Customer management (CRUD operations) |
| **Order-Application-Service** | 8082 | Order management with customer & restaurant validation |
| **Restaurant-Application-Service** | 8083 | Restaurant management (CRUD operations) |
| **Delivery-Application-Service** | 8084 | Delivery tracking with order validation |
| **Payment-Application-Service** | 8085 | Payment processing with order validation |
| **Authentication-Application-Service** | 8086 | Authentication & authorization with JWT |

## 💻 Technology Stack

- **Java 21**
- **Spring Boot 4.0.1**
- **Spring Cloud 2025.1.0**
- **Spring Cloud Gateway** (API Gateway)
- **Spring Data JPA**
- **Spring Cloud Netflix Eureka** (Service Discovery)
- **Spring Cloud OpenFeign** (Inter-service communication)
- **Spring Security 6.x** (Authentication & Authorization)
- **JWT (JSON Web Tokens)** (Stateless authentication via jjwt 0.12.6)
- **MySQL** (Database)
- **Lombok** (Boilerplate reduction)
- **Jakarta Validation** (Input validation)
- **Spring Boot Actuator** (Monitoring)

## 🔗 Service Communication

### Integration Map

| Source Service | Target Service | Purpose |
|----------------|----------------|---------|
| Order → Customer | Validate customer exists before order creation |
| Order → Restaurant | Validate restaurant exists before order creation |
| Payment → Order | Validate order exists before payment processing |
| Delivery → Order | Validate order and fetch customer details |
| Delivery → Customer | Direct customer lookup (fallback) |

### Feign Clients

Each service uses Feign clients for declarative REST communication:

```java
@FeignClient(name = "CUSTOMER-APPLICATION-SERVICE")
public interface CustomerClient {
    @GetMapping("/customers/{customerId}")
    CustomerDto getCustomer(@PathVariable("customerId") Long customerId);
}
```

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- MySQL 8.0+

### Database Setup

Create the following databases in MySQL:

```sql
CREATE DATABASE customerdb;
CREATE DATABASE orderdb;
CREATE DATABASE restaurantdb;
CREATE DATABASE deliverydb;
CREATE DATABASE paymentdb;
CREATE DATABASE authdb;
```

### Starting the Services

Start services in this order:

1. **Eureka Server** (must start first)
   ```bash
   cd Online-Food-Application-Service
   mvn spring-boot:run
   ```

2. **Authentication Service** (start early for gateway)
   ```bash
   cd Authentication-Application-Service
   mvn spring-boot:run
   ```

3. **Independent Services** (can start in parallel)
   ```bash
   cd Customer-Application-Service && mvn spring-boot:run
   cd Restaurant-Application-Service && mvn spring-boot:run
   ```

4. **Dependent Services** (start after Customer & Restaurant)
   ```bash
   cd Order-Application-Service && mvn spring-boot:run
   cd Payment-Application-Service && mvn spring-boot:run
   cd Delivery-Application-Service && mvn spring-boot:run
   ```

5. **API Gateway** (start last)
   ```bash
   cd ApiGateway-Service-Application
   mvn spring-boot:run
   ```

### Verify Services

- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080 (all APIs via gateway)
- **Customer API**: http://localhost:8081/customers
- **Order API**: http://localhost:8082/orders
- **Restaurant API**: http://localhost:8083/restaurants
- **Delivery API**: http://localhost:8084/deliveries
- **Payment API**: http://localhost:8085/payments
- **Auth API**: http://localhost:8086/api/auth

## 🔐 API Gateway

All client requests should go through the API Gateway (port 8080):

### Public Routes (No Authentication)
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token
- `GET /api/auth/validate` - Validate JWT token

### Protected Routes (Require JWT Token)
- `/api/customers/**` - Customer operations
- `/api/orders/**` - Order operations
- `/api/restaurants/**` - Restaurant operations
- `/api/deliveries/**` - Delivery operations
- `/api/payments/**` - Payment operations

### Request Headers
All protected endpoints require:
```
Authorization: Bearer <your-jwt-token>
```

The gateway adds these headers to downstream services:
- `X-User-Id` - Authenticated user's ID
- `X-User-Name` - Authenticated user's username
- `X-User-Email` - Authenticated user's email
- `X-User-Role` - Authenticated user's role

## 🔑 Authentication

### User Roles
| Role | Description |
|------|-------------|
| `CUSTOMER` | Regular customer placing orders |
| `RESTAURANT_OWNER` | Restaurant management access |
| `DELIVERY_AGENT` | Delivery operations access |
| `ADMIN` | Full system access |

### Register User
```bash
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
    "username": "john_doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "CUSTOMER"
}
```

### Login
```bash
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
    "username": "john_doe",
    "password": "password123"
}
```

Response:
```json
{
    "token": "eyJhbGciOiJIUzI1NiIs...",
    "tokenType": "Bearer",
    "expiresIn": 86400000,
    "username": "john_doe",
    "email": "john@example.com",
    "role": "CUSTOMER"
}
```

## 📡 API Endpoints

### Authentication Service (8086 / via Gateway 8080)

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register new user | No |
| POST | `/api/auth/login` | Login and get JWT | No |
| GET | `/api/auth/validate` | Validate JWT token | Yes (Bearer Token) |

### Customer Service (8081 / via Gateway: /api/customers)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/customers` | Get all customers |
| GET | `/customers/{id}` | Get customer by ID |
| POST | `/customers` | Create new customer |
| PUT | `/customers/{id}` | Update customer |
| DELETE | `/customers/{id}` | Delete customer |

### Order Service (8082)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/orders` | Get all orders |
| GET | `/orders/{id}` | Get order by ID |
| GET | `/orders/customer/{customerId}` | Get orders by customer |
| POST | `/orders` | Create new order |
| PUT | `/orders/{id}` | Update order |
| DELETE | `/orders/{id}` | Delete order |

**Create Order Request:**
```json
{
    "customerId": 1,
    "restaurantId": 1,
    "items": "Burger, Fries, Coke",
    "totalAmount": 25.99
}
```

### Restaurant Service (8083)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/restaurants` | Get all restaurants |
| GET | `/restaurants/{id}` | Get restaurant by ID |
| POST | `/restaurants` | Create new restaurant |
| PUT | `/restaurants/{id}` | Update restaurant |
| DELETE | `/restaurants/{id}` | Delete restaurant |

### Delivery Service (8084)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/deliveries` | Get all deliveries |
| GET | `/deliveries/{id}` | Get delivery by ID |
| POST | `/deliveries` | Create new delivery |
| PUT | `/deliveries/{id}/status` | Update delivery status |
| DELETE | `/deliveries/{id}` | Delete delivery |

### Payment Service (8085)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/payments` | Get all payments |
| GET | `/payments/{id}` | Get payment by ID |
| GET | `/payments/order/{orderId}` | Get payment by order |
| POST | `/payments` | Create new payment |
| PUT | `/payments/{id}/status` | Update payment status |
| DELETE | `/payments/{id}` | Delete payment |

## 🗄️ Database Configuration

Each service connects to its own database. Configure in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/[database_name]
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

## 📊 Actuator Endpoints

All services expose actuator endpoints for monitoring:

| Endpoint | Description |
|----------|-------------|
| `/actuator/health` | Health status |
| `/actuator/info` | Application info |
| `/actuator/gateway/routes` | List all gateway routes (Gateway only) |

---

**Author:** CTS  
**Version:** 2.0  
**Last Updated:** January 7, 2026
**Last Updated:** January 6, 2026
