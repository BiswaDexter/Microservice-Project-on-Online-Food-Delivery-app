package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main entry point for the Restaurant Application Service.
 * <p>
 * This microservice handles all restaurant-related operations including:
 * <ul>
 *   <li>Creating new restaurants</li>
 *   <li>Retrieving restaurant information</li>
 *   <li>Updating restaurant details</li>
 *   <li>Deleting restaurants</li>
 * </ul>
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@SpringBootApplication
@EnableDiscoveryClient
public class RestaurantApplicationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestaurantApplicationServiceApplication.class, args);
	}
}
