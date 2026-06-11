package com.cts.exception;

/**
 * Custom exception thrown when a requested resource is not found.
 * <p>
 * This exception is typically thrown when attempting to retrieve, update,
 * or delete a resource (e.g., Customer, Order) that doesn't exist in the database.
 * </p>
 * 
 * <p>This exception is handled by {@link GlobalExceptionHandler} and results
 * in a 404 Not Found HTTP response.</p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Constructs a new ResourceNotFoundException with the specified message.
     * 
     * @param message the detail message explaining which resource was not found
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
