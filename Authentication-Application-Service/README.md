# Authentication Application Service

Microservice responsible for authentication and authorization in the Online Food Ordering System.

## 📋 Overview

This service handles all security-related operations including user registration, login with JWT token generation, and role-based access control.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8086 |
| **Application Name** | AUTHENTICATION-APPLICATION-SERVICE |
| **Database** | authdb |

## 🔗 Dependencies

This service depends on:
- **Eureka Server** - For service discovery

## 📡 API Endpoints

### Public Endpoints (No Authentication Required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Token Validation (Used by API Gateway)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/auth/validate` | Validate JWT token and return user info |

### Protected Endpoints (Admin Only)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| DELETE | `/api/users/{id}` | Delete a user |

### Request/Response Examples

**Register User (POST /api/auth/register)**
```json
{
    "name": "John Doe",
    "email": "john@example.com",
    "username": "johndoe",
    "password": "password123",
    "phone": "1234567890",
    "role": "CUSTOMER"
}
```

**Login (POST /api/auth/login)**
```json
{
    "username": "johndoe",
    "password": "password123"
}
```

**Authentication Response**
```json
{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tokenType": "Bearer",
    "expiresIn": 86400000,
    "userId": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "role": "CUSTOMER",
    "message": "Login successful"
}
```

**Token Validation Response (GET /api/auth/validate)**
```json
{
    "valid": true,
    "userId": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "role": "CUSTOMER",
    "message": "Token is valid"
}
```

## 📁 Project Structure

```
src/main/java/com/cts/
├── AuthenticationApplicationServiceApplication.java
├── config/
│   ├── SecurityConfig.java
│   └── UserDetailsConfig.java
├── controller/
│   └── AuthController.java
├── dto/
│   ├── AuthResponse.java
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── TokenValidationResponse.java
│   └── UserDto.java
├── exception/
│   ├── ErrorResponse.java
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   └── UserAlreadyExistsException.java
├── model/
│   ├── User.java
│   └── enums/
│       └── Role.java
├── repository/
│   └── UserRepository.java
├── security/
│   ├── JwtAuthenticationFilter.java
│   └── JwtService.java
└── service/
    └── AuthService.java
```

## 🔐 Security Features

### JWT Authentication
- Stateless authentication using JSON Web Tokens
- Token expiration configurable via `jwt.expiration` property
- Secure signing with HS256 algorithm

### Password Security
- BCrypt password hashing
- Minimum 6 character password requirement

### Role-Based Access Control (RBAC)

| Role | Description |
|------|-------------|
| CUSTOMER | Regular customer (default) |
| RESTAURANT_OWNER | Restaurant owner/manager |
| DELIVERY_AGENT | Delivery personnel |
| ADMIN | System administrator |

## 🔑 Using JWT Tokens

After login, include the JWT token in subsequent requests:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## 💾 Database Setup

Create the authentication database:

```sql
CREATE DATABASE authdb;
```

The `users` table will be auto-created with these columns:
- `user_id` (PK, auto-increment)
- `name`
- `email` (unique)
- `username` (unique)
- `password` (encrypted)
- `phone`
- `role`
- `is_active`
- `created_at`
- `updated_at`

## 🚀 Running the Service

```bash
cd Authentication-Application-Service
mvn spring-boot:run
```

**Prerequisites:** 
- Eureka Server must be running
- MySQL database `authdb` must exist

## 📊 Actuator Endpoints

| Endpoint | Description |
|----------|-------------|
| `/actuator/health` | Health status |
| `/actuator/info` | Application info |

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 7, 2026
