package com.cts;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Main entry point for the Online Food Application Service (Eureka Server).
 * <p>
 * This application serves as the Netflix Eureka Server for service discovery
 * in the microservices architecture. All other services (Customer-Application-Service
 * and Order-Application-Service) register with this server to enable inter-service
 * communication.
 * </p>
 * 
 * <h3>Key Features:</h3>
 * <ul>
 *   <li>Service Registry - Maintains registry of all microservice instances</li>
 *   <li>Service Discovery - Enables clients to find and communicate with services</li>
 *   <li>Health Monitoring - Tracks service health via heartbeat mechanism</li>
 *   <li>Load Balancing Support - Provides instance lists for client-side load balancing</li>
 * </ul>
 * 
 * <h3>Configuration:</h3>
 * <ul>
 *   <li>Default Port: 8761</li>
 *   <li>Dashboard URL: http://localhost:8761</li>
 * </ul>
 * 
 * <h3>Registered Services:</h3>
 * <ul>
 *   <li>Customer-Application-Service (Port 8081)</li>
 *   <li>Order-Application-Service (Port 8082)</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 * @see org.springframework.cloud.netflix.eureka.server.EnableEurekaServer
 */
@SpringBootApplication
@EnableEurekaServer
public class OnlineFoodApplicationServiceApplication {

    private static final Logger log = LoggerFactory.getLogger(OnlineFoodApplicationServiceApplication.class);

    /**
     * Application entry point.
     * <p>
     * Starts the Spring Boot application with Eureka Server enabled.
     * </p>
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(OnlineFoodApplicationServiceApplication.class, args);
        log.info("Eureka Server started successfully on port 8761");
        log.info("Dashboard available at: http://localhost:8761");
    }
}

