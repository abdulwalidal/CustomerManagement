package com.CustomerManagement.Services;

import com.CustomerManagement.Entity.Customer;
import com.CustomerManagement.Repository.CustomerRepository;
import jdk.jfr.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    CustomerRepository customerRepository;


    @Override
    public ResponseEntity<?> createCustomer (Customer customer) {
        customerRepository.save(customer);
        return new ResponseEntity<>("Your customer is created", HttpStatus.CREATED);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer findByID(Long customerId) {
        Optional<Customer> byId = customerRepository.findById(customerId);
        return byId
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));

    }

    @Override
    public Customer updateCustomer(Customer customer, Long customerId) {
        Optional<Customer> savedCustomerOptional = customerRepository.findById(customerId);
        Customer savedCustomer = savedCustomerOptional
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
        customer.setCustomerId(customerId);
        return customerRepository.save(customer);
    }

    @Override
    public String deleteCustomer(Long customerId) {
        Optional<Customer> savedCustomerOptional = customerRepository.findById(customerId);
        Customer savedCustomer = savedCustomerOptional
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
        customerRepository.delete(savedCustomer);
        return "Your customer is deleted";
    }



}
