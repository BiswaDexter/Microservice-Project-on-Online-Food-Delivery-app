package com.cts.service;

import com.cts.dto.CustomerDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.Customer;
import com.cts.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
// Boot 4 bean override API (preferred over @MockBean)
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
class CustomerServiceTest {

    @MockitoBean
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerService customerService;

    private Customer customer;
    private CustomerDto customerDto;

    @BeforeEach
    void setUp() {
        customer = Customer.builder()
                .customerId(1L)
                .name("John Doe")
                .email("john.doe@example.com")
                .phone("1234567890")
                .address("123 Main St")
                .build();

        customerDto = CustomerDto.builder()
                .customerId(1L)
                .name("John Doe")
                .email("john.doe@example.com")
                .phone("1234567890")
                .address("123 Main St")
                .build();
    }

    @Test
    @DisplayName("Should save a new customer successfully")
    void save_NewCustomer_Success() {
        Customer newCustomer = Customer.builder()
                .name("Jane Doe")
                .email("jane@example.com")
                .phone("0987654321")
                .address("456 Oak St")
                .build();

        when(customerRepository.existsByEmail("jane@example.com")).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenReturn(newCustomer);

        Customer result = customerService.save(newCustomer);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Jane Doe");

        verify(customerRepository).existsByEmail("jane@example.com");
        verify(customerRepository).save(newCustomer);
    }

    @Test
    @DisplayName("Should throw exception when email already exists")
    void save_DuplicateEmail_ThrowsException() {
        Customer newCustomer = Customer.builder()
                .name("Jane Doe")
                .email("john.doe@example.com")
                .phone("0987654321")
                .build();

        when(customerRepository.existsByEmail("john.doe@example.com")).thenReturn(true);

        assertThatThrownBy(() -> customerService.save(newCustomer))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Email already in use");

        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    @DisplayName("Should convert Customer to DTO correctly")
    void toDTO_Success() {
        CustomerDto result = customerService.toDTO(customer);

        assertThat(result.getCustomerId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("John Doe");
        assertThat(result.getEmail()).isEqualTo("john.doe@example.com");
        assertThat(result.getPhone()).isEqualTo("1234567890");
        assertThat(result.getAddress()).isEqualTo("123 Main St");
    }

    @Test
    @DisplayName("Should convert DTO to Customer correctly")
    void toModel_Success() {
        Customer result = customerService.toModel(customerDto);

        assertThat(result.getCustomerId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("John Doe");
        assertThat(result.getEmail()).isEqualTo("john.doe@example.com");
        assertThat(result.getPhone()).isEqualTo("1234567890");
        assertThat(result.getAddress()).isEqualTo("123 Main St");
    }

    @Test
    @DisplayName("Should get customer by ID or throw exception")
    void getOrThrow_Success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        CustomerDto result = customerService.getOrThrow(1L);

        assertThat(result).isNotNull();
        assertThat(result.getCustomerId()).isEqualTo(1L);

        verify(customerRepository).findById(1L);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when customer not found")
    void getOrThrow_NotFound() {
        when(customerRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> customerService.getOrThrow(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Customer not found");

        verify(customerRepository).findById(999L);
    }

    @Test
    @DisplayName("Should return all customers")
    void findAll_Success() {
        when(customerRepository.findAll()).thenReturn(Arrays.asList(customer));

        List<Customer> result = customerService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("John Doe");

        verify(customerRepository).findAll();
    }

    @Test
    @DisplayName("Should delete customer by ID")
    void deleteById_Success() {
        doNothing().when(customerRepository).deleteById(1L);

        customerService.deleteById(1L);

        verify(customerRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Should find customer by ID")
    void findById_Success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        Optional<Customer> result = customerService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("John Doe");

        verify(customerRepository).findById(1L);
    }

    @Test
    @DisplayName("Should return empty when customer not found")
    void findById_NotFound() {
        when(customerRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Customer> result = customerService.findById(999L);

        assertThat(result).isEmpty();

        verify(customerRepository).findById(999L);
    }
}
