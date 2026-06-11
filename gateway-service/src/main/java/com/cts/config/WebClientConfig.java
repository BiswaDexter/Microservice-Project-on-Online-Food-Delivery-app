package com.cts.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration class for WebClient.
 * <p>
 * Provides a load-balanced WebClient for making HTTP calls
 * to other microservices via Eureka service discovery.
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Configuration
public class WebClientConfig {

    /**
     * Creates a load-balanced WebClient builder.
     * <p>
     * The @LoadBalanced annotation enables client-side load balancing
     * using service names registered in Eureka.
     * </p>
     * 
     * @return the WebClient.Builder
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
