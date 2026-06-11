package com.cts.filter;

import com.cts.dto.TokenValidationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Authentication Filter for API Gateway.
 * <p>
 * This filter intercepts all requests to protected endpoints and validates
 * the JWT token by calling the Authentication Service.
 * </p>
 * 
 * <h3>Flow:</h3>
 * <ol>
 *   <li>Extract Authorization header from request</li>
 *   <li>Call Authentication Service to validate token</li>
 *   <li>If valid, add user info headers and forward request</li>
 *   <li>If invalid, return 401 Unauthorized</li>
 * </ol>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
@Slf4j
@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    private final WebClient.Builder webClientBuilder;

    @Autowired
    public AuthenticationFilter(WebClient.Builder webClientBuilder) {
        super(Config.class);
        this.webClientBuilder = webClientBuilder;
    }

    /**
     * Applies the authentication filter logic.
     * 
     * @param config the filter configuration
     * @return the gateway filter
     */
    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            String path = request.getPath().toString();
            
            log.info("Gateway received request for path: {}", path);
            
            // Check if Authorization header is present
            String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            
            if (authHeader == null || authHeader.isEmpty()) {
                log.warn("Missing Authorization header for path: {}", path);
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }
            
            // Validate Authorization header format
            if (!authHeader.startsWith("Bearer ")) {
                log.warn("Invalid Authorization header format for path: {}", path);
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }
            
            log.debug("Validating token for path: {}", path);
            
            // Call Authentication Service to validate token
            return webClientBuilder.build()
                    .get()
                    .uri("lb://AUTHENTICATION-APPLICATION-SERVICE/api/auth/validate")
                    .header(HttpHeaders.AUTHORIZATION, authHeader)
                    .retrieve()
                    .bodyToMono(TokenValidationResponse.class)
                    .flatMap(response -> {
                        if (response != null && response.isValid()) {
                            log.info("Token validated successfully for user: {}", response.getUsername());
                            
                            // Add user info headers to the request for downstream services
                            ServerHttpRequest modifiedRequest = request.mutate()
                                    .header("X-User-Id", String.valueOf(response.getUserId()))
                                    .header("X-User-Name", response.getUsername())
                                    .header("X-User-Email", response.getEmail())
                                    .header("X-User-Role", response.getRole())
                                    .build();
                            
                            return chain.filter(exchange.mutate().request(modifiedRequest).build());
                        } else {
                            log.warn("Token validation failed: {}", 
                                    response != null ? response.getMessage() : "No response");
                            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                            return exchange.getResponse().setComplete();
                        }
                    })
                    .onErrorResume(error -> {
                        log.error("Error validating token: {}", error.getMessage());
                        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                        return exchange.getResponse().setComplete();
                    });
        };
    }

    /**
     * Configuration class for the Authentication Filter.
     */
    public static class Config {
        // Configuration properties can be added here if needed
    }
}
