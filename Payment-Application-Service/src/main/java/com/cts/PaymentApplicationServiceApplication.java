package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main entry point for the Payment Application Service.
 * <p>
 * This microservice handles all payment-related operations including:
 * <ul>
 *   <li>Creating new payments</li>
 *   <li>Retrieving payment information</li>
 *   <li>Updating payment status</li>
 *   <li>Deleting payments</li>
 * </ul>
 * </p>
 * <p>
 * Integrates with Order-Application-Service via Feign client for order validation.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class PaymentApplicationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymentApplicationServiceApplication.class, args);
	}
}
