package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main entry point for the Order Application Service.
 * <p>
 * This microservice handles all order-related operations including:
 * <ul>
 *   <li>Creating new orders</li>
 *   <li>Retrieving order information</li>
 *   <li>Updating order details</li>
 *   <li>Deleting orders</li>
 *   <li>Querying orders by customer</li>
 * </ul>
 * </p>
 * 
 * <p>The service integrates with:</p>
 * <ul>
 *   <li>Eureka Discovery Server for service registration</li>
 *   <li>Customer-Application-Service via Feign Client for customer validation</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class OrderApplicationServiceApplication {

	/**
	 * Main method to start the Spring Boot application.
	 * 
	 * @param args command line arguments passed to the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(OrderApplicationServiceApplication.class, args);
	}

}
