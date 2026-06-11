# Customer Application Service

Microservice responsible for managing customers in the Online Food Ordering System.

## 📋 Overview

This service handles all customer-related operations including creation, retrieval, update, and deletion of customers. It is a core service that Order and Delivery services depend on for customer validation.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8081 |
| **Application Name** | CUSTOMER-APPLICATION-SERVICE |
| **Database** | customerdb |

## 🔗 Dependencies

This service depends on:
- **Eureka Server** - For service discovery

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/customers` | Get all customers |
| GET | `/customers/{id}` | Get customer by ID |
| POST | `/customers` | Create new customer |
| PUT | `/customers/{id}` | Update customer |
| DELETE | `/customers/{id}` | Delete customer |

### Request/Response Examples

**Create Customer (POST /customers)**
```json
{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "1234567890",
    "address": "123 Main Street, City, State 12345"
}
```

**Customer Response**
```json
{
    "customerId": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "1234567890",
    "address": "123 Main Street, City, State 12345"
}
```

## 📁 Project Structure

```
src/main/java/com/cts/
├── CustomerApplicationServiceApplication.java
├── controller/
│   └── CustomerController.java
├── dto/
│   ├── CustomerRequestDto.java
│   └── CustomerResponseDto.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── model/
│   └── Customer.java
├── repository/
│   └── CustomerRepository.java
└── service/
    └── CustomerService.java
```

## ✅ Validation Rules

| Field | Validation |
|-------|------------|
| name | Required, not blank |
| email | Required, valid email format |
| phone | Required, not blank |
| address | Required, not blank |

## 🚀 Running the Service

```bash
cd Customer-Application-Service
mvn spring-boot:run
```

**Prerequisites:** Eureka Server must be running.

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 6, 2026
