# Restaurant Application Service

Microservice responsible for managing restaurants in the Online Food Ordering System.

## 📋 Overview

This service handles all restaurant-related operations including creation, retrieval, update, and deletion of restaurants. It is a core service that Order service depends on for restaurant validation.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8083 |
| **Application Name** | RESTAURANT-APPLICATION-SERVICE |
| **Database** | restaurantdb |

## 🔗 Dependencies

This service depends on:
- **Eureka Server** - For service discovery

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/restaurants` | Get all restaurants |
| GET | `/restaurants/{id}` | Get restaurant by ID |
| POST | `/restaurants` | Create new restaurant |
| PUT | `/restaurants/{id}` | Update restaurant |
| DELETE | `/restaurants/{id}` | Delete restaurant |

### Request/Response Examples

**Create Restaurant (POST /restaurants)**
```json
{
    "name": "Pizza Palace",
    "address": "456 Food Avenue, City",
    "cuisineType": "Italian",
    "rating": 4.5
}
```

**Restaurant Response**
```json
{
    "restaurantId": 1,
    "name": "Pizza Palace",
    "address": "456 Food Avenue, City",
    "cuisineType": "Italian",
    "rating": 4.5
}
```

## 📁 Project Structure

```
src/main/java/com/cts/
├── RestaurantApplicationServiceApplication.java
├── controller/
│   └── RestaurantController.java
├── dto/
│   ├── RestaurantRequestDto.java
│   └── RestaurantResponseDto.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── model/
│   └── Restaurant.java
├── repository/
│   └── RestaurantRepository.java
└── service/
    └── RestaurantService.java
```

## 🍽️ Cuisine Types

Common cuisine types supported:
- Italian
- Chinese
- Indian
- Mexican
- American
- Japanese
- Thai
- Mediterranean

## ⭐ Rating

Restaurant ratings are on a scale of 0.0 to 5.0.

## 🚀 Running the Service

```bash
cd Restaurant-Application-Service
mvn spring-boot:run
```

**Prerequisites:** Eureka Server must be running.

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 6, 2026
