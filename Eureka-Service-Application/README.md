# Online Food Application Service (Eureka Server)

Service Discovery Server for the Online Food Ordering System microservices architecture.

## 📋 Overview

This service acts as the Eureka Server for service discovery. All microservices register themselves with this server, enabling dynamic service lookup and load balancing.

## 🔧 Configuration

| Property | Value |
|----------|-------|
| **Port** | 8761 |
| **Application Name** | ONLINE-FOOD-APPLICATION-SERVICE |

## 🏗️ Role in Architecture

```
                    ┌─────────────────────────────────┐
                    │     Eureka Server (8761)        │
                    │  Online-Food-Application-Service│
                    └───────────────┬─────────────────┘
                                    │
        ┌───────────────────────────┼───────────────────────────┐
        │                           │                           │
        ▼                           ▼                           ▼
   Customer (8081)           Restaurant (8083)            Order (8082)
        ▲                                                      │
        │                         ┌────────────────────────────┤
        │                         ▼                            ▼
        └─────────────────── Delivery (8084)           Payment (8085)
```

## 📡 Eureka Dashboard

Once started, access the Eureka dashboard at:

**URL:** http://localhost:8761

The dashboard shows:
- List of registered services
- Service health status
- Instance details
- Availability zones

## 🔗 Registered Services

| Service | Application Name |
|---------|-----------------|
| Customer | CUSTOMER-APPLICATION-SERVICE |
| Order | ORDER-APPLICATION-SERVICE |
| Restaurant | RESTAURANT-APPLICATION-SERVICE |
| Delivery | DELIVERY-APPLICATION-SERVICE |
| Payment | PAYMENT-APPLICATION-SERVICE |

## ⚙️ Key Configuration

```properties
# Server port
server.port=8761

# Eureka server configuration
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false

# Dashboard enabled
eureka.server.enableSelfPreservation=true
```

## 🚀 Running the Service

```bash
cd Online-Food-Application-Service
mvn spring-boot:run
```

**Note:** This must be the FIRST service started before any other microservices.

## 📊 Health Check

Access health status at:
- **Health:** http://localhost:8761/actuator/health
- **Info:** http://localhost:8761/actuator/info

---

**Author:** CTS  
**Version:** 1.0  
**Last Updated:** January 6, 2026
