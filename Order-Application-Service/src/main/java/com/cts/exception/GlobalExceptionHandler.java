package com.cts.exception;

import lombok.Builder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import feign.FeignException;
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
 * Global exception handler for the Order-Application-Service.
 * <p>
 * Provides centralized exception handling across all controllers using
 * {@link RestControllerAdvice}. Converts exceptions to standardized
 * JSON error responses with appropriate HTTP status codes.
 * </p>
 * 
 * <h3>Handled Exceptions:</h3>
 * <ul>
 *   <li>{@link ResourceNotFoundException} → 404 Not Found</li>
 *   <li>{@link NoResourceFoundException} → 404 Not Found (static resources like favicon.ico)</li>
 *   <li>{@link FeignException} → 404/503 (Customer service communication errors)</li>
 *   <li>{@link IllegalArgumentException} → 400 Bad Request</li>
 *   <li>{@link MethodArgumentNotValidException} → 400 Bad Request (Validation)</li>
 *   <li>{@link HttpMessageNotReadableException} → 400 Bad Request (Malformed JSON)</li>
 *   <li>{@link DataIntegrityViolationException} → 409 Conflict</li>
 *   <li>{@link Exception} → 500 Internal Server Error (catch-all)</li>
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
     * <p>
     * Thrown when a requested order or customer cannot be found.
     * </p>
     * 
     * @param ex the exception containing the error message
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 404 status and error details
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
     * <p>
     * Thrown when invalid arguments are passed to service methods.
     * </p>
     * 
     * @param ex the exception containing the error message
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 400 status and error details
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex, ServletWebRequest request) {
        log.warn("Bad Request: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), request);
    }

    /**
     * Handles MethodArgumentNotValidException (400 Bad Request).
     * <p>
     * Thrown when @Valid validation on request DTOs fails.
     * Aggregates all field errors into a single message.
     * </p>
     * 
     * @param ex the exception containing validation errors
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 400 status and validation error details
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
     * Handles HttpMessageNotReadableException (400 Bad Request).
     * <p>
     * Thrown when the request body contains malformed JSON or
     * cannot be deserialized to the expected type.
     * </p>
     * 
     * @param ex the exception containing the parse error
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 400 status and error details
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException ex, ServletWebRequest request) {
        log.warn("Malformed JSON: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "Malformed JSON", "Request body is invalid or malformed.", request);
    }

    /**
     * Handles DataIntegrityViolationException (409 Conflict).
     * <p>
     * Thrown when database constraints are violated (unique, foreign key, etc.).
     * </p>
     * 
     * @param ex the exception containing the constraint violation
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 409 status and error details
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleIntegrity(DataIntegrityViolationException ex, ServletWebRequest request) {
        log.warn("Data integrity violation: {}", ex.getMostSpecificCause().getMessage());
        return build(HttpStatus.CONFLICT, "Conflict", "Operation violates data integrity constraints.", request);
    }

    /**
     * Handles FeignException for inter-service communication errors.
     * <p>
     * Thrown when Feign client calls to other services fail.
     * Returns appropriate status based on the original error.
     * </p>
     * 
     * @param ex the Feign exception containing the error details
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with appropriate status and error details
     */
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ErrorResponse> handleFeignException(FeignException ex, ServletWebRequest request) {
        log.warn("Feign client error: status={}, message={}", ex.status(), ex.getMessage());
        if (ex.status() == 404) {
            return build(HttpStatus.NOT_FOUND, "Not Found", "Customer not found with the provided ID.", request);
        }
        return build(HttpStatus.SERVICE_UNAVAILABLE, "Service Unavailable", 
                "Unable to communicate with Customer Service. Please try again later.", request);
    }

    /**
     * Handles all uncaught exceptions (500 Internal Server Error).
     * <p>
     * Acts as a catch-all handler for any unexpected exceptions not
     * handled by other specific handlers.
     * </p>
     * 
     * @param ex the unexpected exception
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity with 500 status and generic error message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, ServletWebRequest request) {
        log.error("Unexpected error", ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error",
                "An unexpected error occurred. Please try again later.", request);
    }

    /**
     * Builds a consistent error response.
     * 
     * @param status the HTTP status code
     * @param error the error type description
     * @param message the detailed error message
     * @param request the servlet web request for extracting URI
     * @return ResponseEntity containing the error response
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
     * Contains timestamp, status code, error type, message, and request path.
     * </p>
     */
    @Data
    @Builder
    public static class ErrorResponse {
        /** ISO-8601 timestamp when the error occurred. */
        private String timestamp;
        /** HTTP status code (e.g., 404, 400, 500). */
        private int status;
        /** Error type description (e.g., "Not Found", "Bad Request"). */
        private String error;
        /** Detailed error message. */
        private String message;
        /** Request URI that caused the error. */
        private String path;
    }
}
