package com.cts.service;

import com.cts.dto.*;
import com.cts.exception.ResourceNotFoundException;
import com.cts.feignclient.OrderClient;
import com.cts.model.enums.*;
import com.cts.model.*;
import com.cts.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
 
import java.time.LocalDateTime;
import java.util.List;

/**
 * Service class for managing Payment business logic.
 * <p>
 * Provides methods for CRUD operations on payments with integration
 * to the Order-Application-Service via Feign client for order validation.
 * </p>
 * 
 * <h3>Features:</h3>
 * <ul>
 *   <li>Order validation via Feign client before payment creation</li>
 *   <li>Automatic payment status initialization to INITIATED</li>
 *   <li>Automatic timestamp generation for payment creation</li>
 *   <li>Comprehensive logging for all operations</li>
 * </ul>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-06
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {
 
    private final PaymentRepository repository;
    private final OrderClient orderClient;
 
    /**
     * Creates a new payment for an order.
     * <p>
     * Validates that the order exists via Feign client before creating the payment.
     * Sets the payment status to INITIATED and records the current timestamp.
     * </p>
     * 
     * @param dto the payment request containing orderId, amount, and paymentMethod
     * @return the created payment details
     * @throws ResourceNotFoundException if the order doesn't exist
     */
    public PaymentResponseDto create(PaymentRequestDto dto) {
        log.info("Creating payment for orderId={}, amount={}", dto.getOrderId(), dto.getAmount());

        // Validate order exists
        OrderDto order = validateOrder(dto.getOrderId());
        log.debug("Order validated: orderId={}, totalAmount={}", order.getOrderId(), order.getTotalAmount());

        Payment payment = Payment.builder()
                .orderId(dto.getOrderId())
                .amount(dto.getAmount())
                .paymentMethod(dto.getPaymentMethod())
                .status(PaymentStatus.INITIATED)
                .createdAt(LocalDateTime.now())
                .build();

        Payment saved = repository.save(payment);
        log.info("Payment created: paymentId={}, orderId={}", saved.getPaymentId(), saved.getOrderId());
        return toDto(saved);
    }

    /**
     * Validates that an order exists via Order-Application-Service.
     * 
     * @param orderId the order ID to validate
     * @return the order details if found
     * @throws ResourceNotFoundException if order doesn't exist
     */
    private OrderDto validateOrder(Long orderId) {
        log.debug("Validating order from Order-Application-Service: orderId={}", orderId);
        try {
            OrderDto order = orderClient.getOrder(orderId);
            if (order == null) {
                log.warn("Order not found: orderId={}", orderId);
                throw new ResourceNotFoundException("Order not found: " + orderId);
            }
            return order;
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to validate order: orderId={}, error={}", orderId, e.getMessage());
            throw new ResourceNotFoundException("Order not found or service unavailable: " + orderId);
        }
    }
 
    public PaymentResponseDto getById(Long id) {
        log.info("Fetching payment id={}", id);
        return toDto(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id)));
    }
 
    public PaymentResponseDto getByOrderId(Long orderId) {
        log.info("Fetching payment for orderId={}", orderId);
        return toDto(repository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for order: " + orderId)));
    }
 
    public List<PaymentResponseDto> getAll() {
        log.debug("Fetching all payments");
        List<PaymentResponseDto> payments = repository.findAll().stream().map(this::toDto).toList();
        log.info("Retrieved {} payments", payments.size());
        return payments;
    }
 
    public PaymentResponseDto updateStatus(Long id, PaymentStatus status) {
        log.info("Updating payment status id={} status={}", id, status);

        Payment payment = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id));
        payment.setStatus(status);

        Payment saved = repository.save(payment);
        log.info("Payment status updated: paymentId={}, status={}", id, status);
        return toDto(saved);
    }
 
    public void delete(Long id) {
        log.warn("Deleting payment id={}", id);
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Payment not found: " + id);
        }
        repository.deleteById(id);
        log.info("Payment deleted: paymentId={}", id);
    }
 
    private PaymentResponseDto toDto(Payment p) {
        return PaymentResponseDto.builder()
                .paymentId(p.getPaymentId())
                .orderId(p.getOrderId())
                .amount(p.getAmount())
                .paymentMethod(p.getPaymentMethod())
                .status(p.getStatus())
                .createdAt(p.getCreatedAt())
                .build();
    }
}