package com.Dairy.Dairydemo.Services;

import com.Dairy.Dairydemo.DairyModel.Customer;
import com.Dairy.Dairydemo.DairyRepository.CustomerRepository;
import com.Dairy.Dairydemo.DairyService.CustomerService.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CustomerTest {
    @InjectMocks
    private CustomerService customerService;

    @Mock
    private CustomerRepository customerRepository;

    private Customer customer;
    LocalDate l= LocalDate.now();


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        customer = new Customer();
        customer.setId(1);
        customer.setName("Gaurav Ramchandra Chavan");
        customer.setAddress("Pune");
        customer.setMob_no("9096540051");
        customer.setDate(l);
        customer.setLocation("Maharashtra");
        customer.setToday_outstanding("100");
        customer.setOverall_outstanding("500");
    }

    @Test
    public void testValidCustomerSave() {
        when(customerRepository.save(customer)).thenReturn(customer);
        Customer savedCustomer = customerService.createCustomer(customer);
        assertNotNull(savedCustomer);
        assertEquals(1, savedCustomer.getId());
        assertEquals("Gaurav Ramchandra Chavan", savedCustomer.getName());
        assertEquals("Pune", savedCustomer.getAddress());
        assertEquals("9096540051", savedCustomer.getMob_no());
        assertEquals(l, savedCustomer.getDate());
        assertEquals("Maharashtra", savedCustomer.getLocation());
        assertEquals("100", savedCustomer.getToday_outstanding());
        assertEquals("500", savedCustomer.getOverall_outstanding());
    }

    @Test
    public void testInvalidName() {
        customer.setName("");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(customer));
        assertEquals("Please Enter Entire name", exception.getMessage());
    }

    @Test
    public void testEmptyMobile() {
        customer.setMob_no(null);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(customer));
        assertEquals("Mobile number is required.", exception.getMessage());
    }
    @Test
    public void testInvalidMobile() {
        customer.setMob_no("68398");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(customer));
        assertEquals("Mobile number must be exactly 10 digits.", exception.getMessage());
    }


    @Test
    public void testEmptyAddress() {
        customer.setAddress(null);
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
            customerService.createCustomer(customer));
        assertEquals("Address is required.", exception.getMessage());
    }
    @Test
    public void testNullAddress() {
        customer.setAddress("");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(customer));
        assertEquals("Address is required.", exception.getMessage());
    }
    @Test
    public void testInvalidAddress() {
        customer.setAddress("A");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(customer));
        assertEquals("Address must be between 5 and 100 characters.", exception.getMessage());
    }

    @Test
    public void testInvalidLocation() {
        customer.setLocation("");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(customer));
        assertEquals("Location is required.", exception.getMessage());
    }

    @Test
    public void testNullDate() {
        customer.setDate(null);
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
            customerService.createCustomer(customer));
        assertEquals("Date is required.", exception.getMessage());
    }
    @Test
    public void testFutureDate() {
        customer.setDate(LocalDate.of(2026, 10, 1));
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
            customerService.createCustomer(customer));
        assertEquals("Date cannot be in the future.", exception.getMessage());
    }

    @Test
    public void testInvalidTodayOutstanding() {
        customer.setToday_outstanding("-10");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            customerService.createCustomer(customer);
        });
        assertEquals("Today's outstanding must be zero or positive.", exception.getMessage());
    }

    @Test
    public void testInvalidOverallOutstanding() {
        customer.setOverall_outstanding("o");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            customerService.createCustomer(customer);
        });
        assertEquals("Overall outstanding must be a numeric value.", exception.getMessage());
    }

    @Test
    public void testFindById() {
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        Customer found = customerService.getById(1);
        assertNotNull(found);
        assertEquals("Gaurav Ramchandra Chavan", found.getName());
    }

    @Test
    public void testDeleteCustomer() {
        doNothing().when(customerRepository).deleteById(1);
        customerRepository.deleteById(1);
        verify(customerRepository, times(1)).deleteById(1);
    }

    @Test
    public void testUpdateCustomer() {
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        customer.setName("Updated Name");
        when(customerRepository.save(customer)).thenReturn(customer);
        Customer updated = customerService.updateCustomer(1, customer);
        assertNotNull(updated);
        assertEquals("Updated Name", updated.getName());
    }
}
