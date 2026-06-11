package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main entry point for the Authentication Application Service.
 * <p>
 * This microservice handles all authentication and authorization operations including:
 * <ul>
 *   <li>User registration</li>
 *   <li>User login with JWT token generation</li>
 *   <li>Token validation</li>
 *   <li>Role-based access control</li>
 * </ul>
 * </p>
 * <p>
 * Uses JWT (JSON Web Tokens) for stateless authentication across microservices.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@SpringBootApplication
@EnableDiscoveryClient
public class AuthenticationApplicationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthenticationApplicationServiceApplication.class, args);
    }
}
