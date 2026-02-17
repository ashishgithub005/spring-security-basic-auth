package com.spirng.security.service;

import com.spirng.security.entity.Customer;
import com.spirng.security.model.CustomerRequest;

public interface CustomerService {
    Customer saveCustomer(CustomerRequest customerRequest);
}
