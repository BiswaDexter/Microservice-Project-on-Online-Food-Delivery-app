package com.cts.exception;

import lombok.Builder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.Instant;
import java.util.stream.Collectors;

/**
 * Global exception handler for the Customer Application Service.
 * <p>
 * This class provides centralized exception handling across all controllers
 * using Spring's {@link RestControllerAdvice}. It converts exceptions into
 * standardized error responses with appropriate HTTP status codes.
 * </p>
 * 
 * <h3>Handled Exceptions:</h3>
 * <ul>
 *   <li>ResourceNotFoundException → 404 Not Found</li>
 *   <li>NoResourceFoundException → 404 Not Found (static resources like favicon.ico)</li>
 *   <li>IllegalArgumentException → 400 Bad Request</li>
 *   <li>MethodArgumentNotValidException → 400 Bad Request (validation errors)</li>
 *   <li>HttpMessageNotReadableException → 400 Bad Request (malformed JSON)</li>
 *   <li>DataIntegrityViolationException → 409 Conflict</li>
 *   <li>Exception (catch-all) → 500 Internal Server Error</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@RestControllerAdvice 
public class GlobalExceptionHandler {

    /**
     * Handles ResourceNotFoundException (404 Not Found).
     * 
     * @param ex the exception that was thrown
     * @param request the current web request
     * @return ResponseEntity with error details and 404 status
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, ServletWebRequest request) {
        log.warn("Not Found: {}", ex.getMessage());
        return build(HttpStatus.NOT_FOUND, "Not Found", ex.getMessage(), request);
    }

    /**
     * Handles NoResourceFoundException for static resources like favicon.ico.
     * <p>
     * Silently returns 404 without logging to avoid cluttering logs.
     * </p>
     * 
     * @param ex the exception for missing static resources
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 404 status
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Void> handleNoResourceFound(NoResourceFoundException ex, ServletWebRequest request) {
        return ResponseEntity.notFound().build();
    }

    /**
     * Handles IllegalArgumentException (400 Bad Request).
     * 
     * @param ex the exception that was thrown
     * @param request the current web request
     * @return ResponseEntity with error details and 400 status
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex, ServletWebRequest request) {
        log.warn("Bad Request: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), request);
    }

    /**
     * Handles validation errors from @Valid annotations (400 Bad Request).
     * 
     * @param ex the validation exception containing field errors
     * @param request the current web request
     * @return ResponseEntity with field-specific error messages and 400 status
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, ServletWebRequest request) {
        String errors = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        log.warn("Validation failed: {}", errors);
        return build(HttpStatus.BAD_REQUEST, "Validation Failed", errors, request);
    }

    /**
     * Handles malformed JSON in request body (400 Bad Request).
     * 
     * @param ex the exception for unreadable HTTP message
     * @param request the current web request
     * @return ResponseEntity with error details and 400 status
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException ex, ServletWebRequest request) {
        log.warn("Malformed JSON: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "Malformed JSON", "Request body is invalid or malformed.", request);
    }

    /**
     * Handles data integrity violations like unique constraint violations (409 Conflict).
     * 
     * @param ex the data integrity exception
     * @param request the current web request
     * @return ResponseEntity with error details and 409 status
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleIntegrity(DataIntegrityViolationException ex, ServletWebRequest request) {
        log.warn("Data integrity violation: {}", ex.getMostSpecificCause().getMessage());
        return build(HttpStatus.CONFLICT, "Conflict", "Operation violates data integrity constraints.", request);
    }

    /**
     * Catch-all handler for unexpected exceptions (500 Internal Server Error).
     * 
     * @param ex the unexpected exception
     * @param request the current web request
     * @return ResponseEntity with generic error message and 500 status
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, ServletWebRequest request) {
        log.error("Unexpected error", ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error",
                "An unexpected error occurred. Please try again later.", request);
    }

    /**
     * Helper method to build consistent error responses.
     * 
     * @param status the HTTP status code
     * @param error the error type description
     * @param message the detailed error message
     * @param request the current web request
     * @return ResponseEntity containing the ErrorResponse
     */
    private ResponseEntity<ErrorResponse> build(HttpStatus status, String error, String message, ServletWebRequest request) {
        ErrorResponse body = ErrorResponse.builder()
                .timestamp(Instant.now().toString())
                .status(status.value())
                .error(error)
                .message(message)
                .path(request.getRequest().getRequestURI())
                .build();
        return ResponseEntity.status(status).body(body);
    }

    /**
     * Standardized error response structure.
     * <p>
     * This inner class defines the JSON structure returned for all error responses.
     * </p>
     */
    @Data
    @Builder
    public static class ErrorResponse {
        /** ISO 8601 timestamp of when the error occurred */
        private String timestamp;
        /** HTTP status code */
        private int status;
        /** Error type description */
        private String error;
        /** Detailed error message */
        private String message;
        /** Request URI that caused the error */
        private String path;
    }
}

