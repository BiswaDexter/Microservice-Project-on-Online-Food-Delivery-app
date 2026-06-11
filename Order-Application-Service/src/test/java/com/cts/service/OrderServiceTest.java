package com.cts.service;

import com.cts.dto.CustomerDto;
import com.cts.dto.OrderRequestDto;
import com.cts.dto.OrderResponseDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.feignclient.CustomerClient;
import com.cts.model.Order;
import com.cts.model.enums.OrderStatus;
import com.cts.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
// Boot 4 bean override API (preferred over @MockBean)
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
class OrderServiceTest {

    @MockitoBean
    private OrderRepository orderRepository;

    @MockitoBean
    private CustomerClient customerClient;

    @Autowired
    private OrderService orderService;

    private Order order;
    private OrderRequestDto requestDto;
    private CustomerDto customerDto;

    @BeforeEach
    void setUp() {
        customerDto = CustomerDto.builder()
                .customerId(1L)
                .name("John Doe")
                .email("john@example.com")
                .phone("1234567890")
                .address("123 Main St")
                .build();

        order = Order.builder()
                .orderId(1L)
                .customerId(1L)
                .totalAmount(99.99)
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        requestDto = new OrderRequestDto();
        requestDto.setCustomerId(1L);
        requestDto.setTotalAmount(99.99);
    }

    @Test
    @DisplayName("Should create an order successfully")
    void create_Success() {
        when(customerClient.getCustomer(1L)).thenReturn(customerDto);
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        OrderResponseDto result = orderService.create(requestDto);

        assertThat(result).isNotNull();
        assertThat(result.getOrderId()).isEqualTo(1L);
        assertThat(result.getTotalAmount()).isEqualTo(99.99);
        assertThat(result.getStatus()).isEqualTo(OrderStatus.CREATED);
        assertThat(result.getCustomer()).isNotNull();
        assertThat(result.getCustomer().getName()).isEqualTo("John Doe");

        verify(customerClient).getCustomer(1L);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    @DisplayName("Should throw exception when customer not found during order creation")
    void create_CustomerNotFound() {
        when(customerClient.getCustomer(1L)).thenReturn(null);

        assertThatThrownBy(() -> orderService.create(requestDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Customer not found");

        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    @DisplayName("Should return all orders")
    void findAll_Success() {
        when(orderRepository.findAll()).thenReturn(Arrays.asList(order));
        when(customerClient.getCustomer(1L)).thenReturn(customerDto);

        List<OrderResponseDto> result = orderService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getOrderId()).isEqualTo(1L);

        verify(orderRepository).findAll();
    }

    @Test
    @DisplayName("Should return order by ID")
    void getById_Success() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(customerClient.getCustomer(1L)).thenReturn(customerDto);

        OrderResponseDto result = orderService.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getOrderId()).isEqualTo(1L);

        verify(orderRepository).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when order not found")
    void getById_NotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.getById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Order not found");

        verify(orderRepository).findById(999L);
    }

    @Test
    @DisplayName("Should update an order successfully")
    void update_Success() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(customerClient.getCustomer(1L)).thenReturn(customerDto);

        OrderResponseDto result = orderService.update(1L, requestDto);

        assertThat(result).isNotNull();
        assertThat(result.getOrderId()).isEqualTo(1L);

        verify(orderRepository).save(any(Order.class));
    }

    @Test
    @DisplayName("Should delete an order successfully")
    void delete_Success() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        doNothing().when(orderRepository).delete(order);

        orderService.delete(1L);

        verify(orderRepository).findById(1L);
        verify(orderRepository).delete(order);
    }

    @Test
    @DisplayName("Should throw exception when deleting non-existent order")
    void delete_NotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.delete(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Order not found");

        verify(orderRepository, never()).delete(any(Order.class));
    }

    @Test
    @DisplayName("Should find orders by customer ID")
    void findByCustomerId_Success() {
        when(customerClient.getCustomer(1L)).thenReturn(customerDto);
        when(orderRepository.findByCustomerId(1L)).thenReturn(Arrays.asList(order));

        List<OrderResponseDto> result = orderService.findByCustomerId(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getOrderId()).isEqualTo(1L);

        verify(orderRepository).findByCustomerId(1L);
    }
}
