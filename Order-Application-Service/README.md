# Order Application Service

Microservice responsible for managing food orders in the Online Food Ordering System.

## 📋 Overview

This service handles all order-related operations including creation, retrieval, update, and deletion of orders. It integrates with Customer and Restaurant services to validate data before order creation.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8082 |
| **Application Name** | ORDER-APPLICATION-SERVICE |
| **Database** | orderdb |

## 🔗 Dependencies

This service depends on:
- **Customer-Application-Service** - For customer validation
- **Restaurant-Application-Service** - For restaurant validation
- **Eureka Server** - For service discovery

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/orders` | Get all orders |
| GET | `/orders/{id}` | Get order by ID |
| GET | `/orders/customer/{customerId}` | Get orders by customer |
| POST | `/orders` | Create new order |
| PUT | `/orders/{id}` | Update order |
| DELETE | `/orders/{id}` | Delete order |

### Request/Response Examples

**Create Order (POST /orders)**
```json
{
    "customerId": 1,
    "restaurantId": 1,
    "items": "Burger, Fries, Coke",
    "totalAmount": 25.99
}
```

**Order Response**
```json
{
    "orderId": 1,
    "customer": {
        "customerId": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "phone": "1234567890",
        "address": "123 Main St"
    },
    "restaurant": {
        "restaurantId": 1,
        "name": "Pizza Palace",
        "address": "456 Food Ave",
        "cuisineType": "Italian",
        "rating": 4.5
    },
    "items": "Burger, Fries, Coke",
    "totalAmount": 25.99,
    "status": "CREATED",
    "createdAt": "2026-01-06T10:30:00"
}
```

## 📁 Project Structure

```
src/main/java/com/cts/
├── OrderApplicationServiceApplication.java
├── controller/
│   └── OrderController.java
├── dto/
│   ├── CustomerDto.java
│   ├── OrderRequestDto.java
│   ├── OrderResponseDto.java
│   └── RestaurantDto.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── feignclient/
│   ├── CustomerClient.java
│   └── RestaurantClient.java
├── model/
│   ├── Order.java
│   └── enums/
│       └── OrderStatus.java
├── repository/
│   └── OrderRepository.java
└── service/
    └── OrderService.java
```

## 🔄 Feign Clients

### CustomerClient
```java
@FeignClient(name = "CUSTOMER-APPLICATION-SERVICE")
public interface CustomerClient {
    @GetMapping("/customers/{customerId}")
    CustomerDto getCustomer(@PathVariable("customerId") Long customerId);
}
```

### RestaurantClient
```java
@FeignClient(name = "RESTAURANT-APPLICATION-SERVICE")
public interface RestaurantClient {
    @GetMapping("/restaurants/{restaurantId}")
    RestaurantDto getRestaurant(@PathVariable("restaurantId") Long restaurantId);
}
```

## 📊 Order Status Values

| Status | Description |
|--------|-------------|
| CREATED | Order has been placed |
| PROCESSING | Order is being prepared |
| COMPLETED | Order has been delivered |
| CANCELLED | Order was cancelled |

## 🚀 Running the Service

```bash
cd Order-Application-Service
mvn spring-boot:run
```

**Prerequisites:** Eureka Server, Customer Service, and Restaurant Service must be running.

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 6, 2026
