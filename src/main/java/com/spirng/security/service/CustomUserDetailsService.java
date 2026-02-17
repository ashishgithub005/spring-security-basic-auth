package com.spirng.security.service;

import com.spirng.security.entity.Customer;
import com.spirng.security.repository.CustomerRepository;
import com.spirng.security.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final CustomerRepository customerRepository;
    private final RoleRepository roleRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Customer> optionalCustomer = customerRepository.findByEmail(email);
        if(optionalCustomer.isPresent()){
            Customer customer = optionalCustomer.get();

            return User
                    .withUsername(customer.getEmail())
                    .password(customer.getPassword())
                    .roles(customer.getRoles().toArray(new String[0]))
                    .build();
        }

        return null;
    }
}
