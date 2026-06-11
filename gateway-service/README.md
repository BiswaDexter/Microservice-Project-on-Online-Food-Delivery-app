# API Gateway Service Application

Central API Gateway for the Online Food Ordering System.

## 📋 Overview

This service acts as a single entry point for all microservices. It handles:
- Request routing to appropriate microservices
- JWT token validation via Authentication Service
- Load balancing across service instances
- Cross-cutting concerns (CORS, logging, etc.)

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8080 |
| **Application Name** | APIGATEWAY-SERVICE-APPLICATION |

## 🔗 Dependencies

This service depends on:
- **Eureka Server** - For service discovery
- **Authentication Service** - For token validation

## 📡 Routes

### Public Routes (No Authentication Required)

| Path | Target Service | Description |
|------|----------------|-------------|
| `/api/auth/**` | Authentication Service | Login, Register, Validate Token |

### Protected Routes (Authentication Required)

| Path | Target Service | Description |
|------|----------------|-------------|
| `/api/customers/**` | Customer Service | Customer operations |
| `/api/orders/**` | Order Service | Order operations |
| `/api/restaurants/**` | Restaurant Service | Restaurant operations |
| `/api/deliveries/**` | Delivery Service | Delivery operations |
| `/api/payments/**` | Payment Service | Payment operations |
| `/api/users/**` | Authentication Service | User management (Admin) |

## 🔐 Authentication Flow

1. Client sends request to Gateway with `Authorization: Bearer <token>`
2. Gateway extracts token from header
3. Gateway calls Authentication Service's `/api/auth/validate` endpoint
4. If token is valid:
   - Gateway adds user info headers (`X-User-Id`, `X-User-Name`, `X-User-Role`)
   - Request is forwarded to target service
5. If token is invalid:
   - Gateway returns `401 Unauthorized`

## 📁 Project Structure

```
src/main/java/com/cts/
├── ApiGatewayServiceApplication.java
├── config/
│   ├── GatewayConfig.java
│   └── WebClientConfig.java
├── dto/
│   └── TokenValidationResponse.java
└── filter/
    └── AuthenticationFilter.java
```

## 🚀 Running the Service

### Prerequisites
1. Eureka Server running on port 8761
2. Authentication Service running on port 8086

### Start the Gateway
```bash
cd ApiGateway-Service-Application
./mvnw spring-boot:run
```

## 📊 Actuator Endpoints

| Endpoint | Description |
|----------|-------------|
| `/actuator/health` | Health check |
| `/actuator/info` | Application info |
| `/actuator/gateway/routes` | List all routes |

## 🧪 Testing

### Test via Gateway

**Register (No Auth Required):**
```bash
POST http://localhost:8080/api/auth/register
```

**Login (No Auth Required):**
```bash
POST http://localhost:8080/api/auth/login
```

**Get Customers (Auth Required):**
```bash
GET http://localhost:8080/api/customers
Headers: Authorization: Bearer <token>
```

**Create Order (Auth Required):**
```bash
POST http://localhost:8080/api/orders
Headers: Authorization: Bearer <token>
```

## 📌 Headers Added by Gateway

When a request is authenticated, the gateway adds these headers for downstream services:

| Header | Description |
|--------|-------------|
| `X-User-Id` | Authenticated user's ID |
| `X-User-Name` | Authenticated user's username |
| `X-User-Email` | Authenticated user's email |
| `X-User-Role` | Authenticated user's role |

## 🔗 Service Ports Reference

| Service | Port |
|---------|------|
| **API Gateway** | 8080 |
| Eureka Server | 8761 |
| Customer Service | 8081 |
| Order Service | 8082 |
| Restaurant Service | 8083 |
| Delivery Service | 8084 |
| Payment Service | 8085 |
| Authentication Service | 8086 |

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 7, 2026