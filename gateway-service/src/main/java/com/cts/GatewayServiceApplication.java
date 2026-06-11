package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main entry point for the API Gateway Service Application.
 * <p>
 * This service acts as a central gateway for all microservices in the
 * Online Food Ordering System. It handles:
 * <ul>
 *   <li>Request routing to appropriate microservices</li>
 *   <li>Token validation via Authentication Service</li>
 *   <li>Load balancing across service instances</li>
 *   <li>Cross-cutting concerns (CORS, logging, etc.)</li>
 * </ul>
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}

