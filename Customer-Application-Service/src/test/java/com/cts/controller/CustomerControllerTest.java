package com.cts.controller;

import com.cts.dto.CustomerDto;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.Customer;
import com.cts.service.CustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = CustomerController.class)
// If you have a global exception handler, import it here so 404 mapping works:
// @Import(GlobalExceptionHandler.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CustomerService customerService;

    private CustomerDto customerDto;
    private Customer customer;

    @BeforeEach
    void setUp() {
        customerDto = CustomerDto.builder()
                .customerId(1L)
                .name("John Doe")
                .email("john.doe@example.com")
                .phone("1234567890")
                .address("123 Main St")
                .build();

        customer = Customer.builder()
                .customerId(1L)
                .name("John Doe")
                .email("john.doe@example.com")
                .phone("1234567890")
                .address("123 Main St")
                .build();
    }

    @Test
    @DisplayName("POST /api/customers - Should create a customer")
    void createCustomer_Success() throws Exception {
        when(customerService.toModel(any(CustomerDto.class))).thenReturn(customer);
        when(customerService.save(any(Customer.class))).thenReturn(customer);
        when(customerService.toDTO(any(Customer.class))).thenReturn(customerDto);

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.customerId").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john.doe@example.com"));

        verify(customerService).toModel(any(CustomerDto.class));
        verify(customerService).save(any(Customer.class));
        verify(customerService).toDTO(any(Customer.class));
    }

    @Test
    @DisplayName("GET /api/customers - Should return all customers")
    void getAllCustomers_Success() throws Exception {
        when(customerService.findAll()).thenReturn(Arrays.asList(customer));
        when(customerService.toDTO(any(Customer.class))).thenReturn(customerDto);

        mockMvc.perform(get("/api/customers")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].customerId").value(1))
                .andExpect(jsonPath("$[0].name").value("John Doe"));

        verify(customerService).findAll();
        verify(customerService, atLeastOnce()).toDTO(any(Customer.class));
    }

    @Test
    @DisplayName("GET /api/customers/{id} - Should return customer by ID")
    void getCustomerById_Success() throws Exception {
        when(customerService.getOrThrow(1L)).thenReturn(customerDto);

        mockMvc.perform(get("/api/customers/{id}", 1L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.customerId").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"));

        verify(customerService).getOrThrow(1L);
    }

    @Test
    @DisplayName("GET /api/customers/{id} - Should return 404 for non-existent customer")
    void getCustomerById_NotFound() throws Exception {
        when(customerService.getOrThrow(999L))
                .thenThrow(new ResourceNotFoundException("Customer not found: 999"));

        mockMvc.perform(get("/api/customers/{id}", 999L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(customerService).getOrThrow(999L);
    }

    @Test
    @DisplayName("PUT /api/customers/{id} - Should update customer")
    void updateCustomer_Success() throws Exception {
        when(customerService.findById(1L)).thenReturn(Optional.of(customer));
        when(customerService.save(any(Customer.class))).thenReturn(customer);
        when(customerService.toDTO(any(Customer.class))).thenReturn(customerDto);

        mockMvc.perform(put("/api/customers/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerId").value(1));

        verify(customerService).findById(1L);
        verify(customerService).save(any(Customer.class));
        verify(customerService).toDTO(any(Customer.class));
    }

    @Test
    @DisplayName("PUT /api/customers/{id} - Should return 404 for non-existent customer")
    void updateCustomer_NotFound() throws Exception {
        when(customerService.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/customers/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDto)))
                .andExpect(status().isNotFound());

        verify(customerService).findById(999L);
        verify(customerService, never()).save(any(Customer.class));
    }

    @Test
    @DisplayName("DELETE /api/customers/{id} - Should delete customer")
    void deleteCustomer_Success() throws Exception {
        when(customerService.findById(1L)).thenReturn(Optional.of(customer));
        doNothing().when(customerService).deleteById(1L);

        mockMvc.perform(delete("/api/customers/{id}", 1L))
                .andExpect(status().isOk());

        verify(customerService).findById(1L);
        verify(customerService).deleteById(1L);
    }

    @Test
    @DisplayName("DELETE /api/customers/{id} - Should return 404 for non-existent customer")
    void deleteCustomer_NotFound() throws Exception {
        when(customerService.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/customers/{id}", 999L))
                .andExpect(status().isNotFound());

        verify(customerService).findById(999L);
        verify(customerService, never()).deleteById(any());
    }
}
