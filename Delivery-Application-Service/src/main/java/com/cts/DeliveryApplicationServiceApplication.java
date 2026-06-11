package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main entry point for the Delivery Application Service.
 * <p>
 * This microservice handles all delivery-related operations including:
 * <ul>
 *   <li>Creating new deliveries for orders</li>
 *   <li>Tracking delivery status</li>
 *   <li>Updating delivery status</li>
 *   <li>Deleting deliveries</li>
 * </ul>
 * </p>
 * <p>
 * Integrates with Order-Application-Service and Customer-Application-Service
 * via Feign clients for order validation and customer information.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class DeliveryApplicationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeliveryApplicationServiceApplication.class, args);
	}
}
