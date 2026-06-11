# Payment Application Service

Microservice responsible for managing payments in the Online Food Ordering System.

## 📋 Overview

This service handles all payment-related operations including creation, retrieval, status updates, and deletion of payments. It integrates with Order service to validate orders before processing payments.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8085 |
| **Application Name** | PAYMENT-APPLICATION-SERVICE |
| **Database** | paymentdb |

## 🔗 Dependencies

This service depends on:
- **Order-Application-Service** - For order validation before payment
- **Eureka Server** - For service discovery

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/payments` | Get all payments |
| GET | `/payments/{id}` | Get payment by ID |
| GET | `/payments/order/{orderId}` | Get payment by order ID |
| POST | `/payments` | Create new payment |
| PUT | `/payments/{id}/status` | Update payment status |
| DELETE | `/payments/{id}` | Delete payment |

### Request/Response Examples

**Create Payment (POST /payments)**
```json
{
    "orderId": 1,
    "amount": 25.99,
    "paymentMethod": "CREDIT_CARD"
}
```

**Payment Response**
```json
{
    "paymentId": 1,
    "orderId": 1,
    "amount": 25.99,
    "paymentMethod": "CREDIT_CARD",
    "status": "INITIATED",
    "createdAt": "2026-01-06T10:35:00"
}
```

## 📁 Project Structure

```
src/main/java/com/cts/
├── PaymentApplicationServiceApplication.java
├── controller/
│   └── PaymentController.java
├── dto/
│   ├── OrderDto.java
│   ├── PaymentRequestDto.java
│   └── PaymentResponseDto.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── feignclient/
│   └── OrderClient.java
├── model/
│   ├── Payment.java
│   └── enums/
│       └── PaymentStatus.java
├── repository/
│   └── PaymentRepository.java
└── service/
    └── PaymentService.java
```

## 🔄 Feign Client

### OrderClient
```java
@FeignClient(name = "ORDER-APPLICATION-SERVICE")
public interface OrderClient {
    @GetMapping("/orders/{orderId}")
    OrderDto getOrder(@PathVariable("orderId") Long orderId);
}
```

## 📊 Payment Status Values

| Status | Description |
|--------|-------------|
| INITIATED | Payment has been created |
| COMPLETED | Payment was successful |
| FAILED | Payment failed |
| REFUNDED | Payment was refunded |

## 💳 Supported Payment Methods

- CREDIT_CARD
- DEBIT_CARD
- UPI
- CASH
- WALLET

## 🚀 Running the Service

```bash
cd Payment-Application-Service
mvn spring-boot:run
```

**Prerequisites:** Eureka Server and Order Service must be running.

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 6, 2026
