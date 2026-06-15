package com.example.ordermanagement.service;

import com.example.ordermanagement.entity.Customer;
import com.example.ordermanagement.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * Creates and saves a new customer.
     *
     * @param customer Customer object received from request
     * @return Saved customer object
     */
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
}