# Delivery Application Service

Microservice responsible for managing deliveries in the Online Food Ordering System.

## 📋 Overview

This service handles all delivery-related operations including creation, tracking, status updates, and deletion of deliveries. It integrates with Order and Customer services to validate orders and fetch customer details.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8084 |
| **Application Name** | DELIVERY-APPLICATION-SERVICE |
| **Database** | deliverydb |

## 🔗 Dependencies

This service depends on:
- **Order-Application-Service** - For order validation and customer info
- **Customer-Application-Service** - For direct customer lookup (fallback)
- **Eureka Server** - For service discovery

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/deliveries` | Get all deliveries |
| GET | `/deliveries/{id}` | Get delivery by ID |
| POST | `/deliveries` | Create new delivery |
| PUT | `/deliveries/{id}/status` | Update delivery status |
| DELETE | `/deliveries/{id}` | Delete delivery |

### Request/Response Examples

**Create Delivery (POST /deliveries)**
```json
{
    "orderId": 1,
    "deliveryAddress": "123 Main St, City, State 12345"
}
```

**Delivery Response**
```json
{
    "deliveryId": 1,
    "orderId": 1,
    "customer": {
        "customerId": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "phone": "1234567890",
        "address": "123 Main St"
    },
    "deliveryAddress": "123 Main St, City, State 12345",
    "status": "ASSIGNED",
    "assignedAt": "2026-01-06T10:40:00"
}
```

## 📁 Project Structure

```
src/main/java/com/cts/
├── DeliveryApplicationServiceApplication.java
├── controller/
│   └── DeliveryController.java
├── dto/
│   ├── CustomerDto.java
│   ├── DeliveryRequestDto.java
│   ├── DeliveryResponseDto.java
│   └── OrderDto.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── feignclient/
│   ├── CustomerClient.java
│   └── OrderClient.java
├── model/
│   ├── Delivery.java
│   └── enums/
│       └── DeliveryStatus.java
├── repository/
│   └── DeliveryRepository.java
└── service/
    └── DeliveryService.java
```

## 🔄 Feign Clients

### OrderClient
```java
@FeignClient(name = "ORDER-APPLICATION-SERVICE")
public interface OrderClient {
    @GetMapping("/orders/{orderId}")
    OrderDto getOrder(@PathVariable("orderId") Long orderId);
}
```

### CustomerClient
```java
@FeignClient(name = "CUSTOMER-APPLICATION-SERVICE")
public interface CustomerClient {
    @GetMapping("/customers/{customerId}")
    CustomerDto getCustomer(@PathVariable("customerId") Long customerId);
}
```

## 📊 Delivery Status Values

| Status | Description |
|--------|-------------|
| ASSIGNED | Delivery person assigned |
| PICKED_UP | Order picked up from restaurant |
| IN_TRANSIT | Order is on the way |
| DELIVERED | Order delivered to customer |
| CANCELLED | Delivery was cancelled |

## 🚀 Running the Service

```bash
cd Delivery-Application-Service
mvn spring-boot:run
```

**Prerequisites:** Eureka Server and Order Service must be running.

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 6, 2026
