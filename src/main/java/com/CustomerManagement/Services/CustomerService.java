package com.CustomerManagement.Services;

import com.CustomerManagement.Entity.Customer;
import jdk.jfr.Category;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CustomerService {
    ResponseEntity<?> createCustomer(Customer customer);
    List<Customer>  getAllCustomers();
    Customer findByID(Long customerId);
    Customer updateCustomer(Customer customer, Long customerId);
    String deleteCustomer(Long customerId);
}
