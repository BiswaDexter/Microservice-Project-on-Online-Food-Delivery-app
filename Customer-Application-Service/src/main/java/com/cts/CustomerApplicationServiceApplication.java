package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main entry point for the Customer Application Service.
 * <p>
 * This microservice handles all customer-related operations including:
 * <ul>
 *   <li>Creating new customers</li>
 *   <li>Retrieving customer information</li>
 *   <li>Updating customer details</li>
 *   <li>Deleting customers</li>
 * </ul>
 * </p>
 * 
 * <p>The service registers itself with Eureka Discovery Server for 
 * service discovery and load balancing in the microservices architecture.</p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@SpringBootApplication
@EnableDiscoveryClient
public class CustomerApplicationServiceApplication {

	/**
	 * Main method to start the Spring Boot application.
	 * 
	 * @param args command line arguments passed to the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(CustomerApplicationServiceApplication.class, args);
	}

}
