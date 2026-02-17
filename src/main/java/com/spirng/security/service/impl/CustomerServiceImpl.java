package com.spirng.security.service.impl;

import com.spirng.security.entity.Customer;
import com.spirng.security.model.CustomerRequest;
import com.spirng.security.repository.CustomerRepository;
import com.spirng.security.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public Customer saveCustomer(CustomerRequest customerRequest) {
        return customerRepository.save(mapToCustomer(customerRequest));
    }

    private Customer mapToCustomer(CustomerRequest customerRequest) {
        Customer customer = new Customer();
        customer.setUsername(customerRequest.getUsername());
        customer.setEmail(customerRequest.getEmail());
        customer.setPassword(passwordEncoder.encode(customerRequest.getPassword()));

        return customer;
    }
}
