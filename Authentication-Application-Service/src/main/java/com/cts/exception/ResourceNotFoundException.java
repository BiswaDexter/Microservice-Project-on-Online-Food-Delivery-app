package com.cts.exception;

/**
 * Exception thrown when a requested resource is not found.
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
