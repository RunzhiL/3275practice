package com.example.prcatice.service;

import com.example.prcatice.model.Customer;
import com.example.prcatice.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;


public class CustomerServiceTest {
    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private CustomerService service;

    public CustomerServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveCustomer(){
        Customer customer = new Customer(101, "Runzzhi", 5000, 3, "Saving-Regular");

        when(repository.save(customer)).thenReturn(customer);

        service.save(customer);

        verify(repository, times(1)).save(customer);
    }

    @Test
    void testExists() {
        when(repository.existsById(101)).thenReturn(true);

        boolean result = service.exists(101);

        assertTrue(result);
        verify(repository).existsById(101);
    }

    @Test
    void testGetById() {
        Customer c = new Customer(200, "Jack", 9000, 5, "Saving-Deluxe");

        when(repository.findById(200)).thenReturn(Optional.of(c));

        Customer found = service.getById(200);

        assertEquals("Jack", found.getCustomerName());
        verify(repository).findById(200);
    }
}
