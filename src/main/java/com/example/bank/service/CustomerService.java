package com.example.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bank.entity.Customer;
import com.example.bank.repository.CustomerRepository;

import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepo; // lowercase c for consistency

    // Register customer
    public Customer registerCustomer(Customer customer) {
        // Optional: add password hashing here before saving
        return customerRepo.save(customer);
    }

    // Login customer
    public Customer login(String email, String password) {
        Optional<Customer> customer = customerRepo.findByEmail(email);
        if (customer.isPresent() && customer.get().getPassword().equals(password)) {
            return customer.get();
        }
        return null;
    }

    // Update profile
    public Customer updateProfile(int id, Customer updatedCustomer) {
        Optional<Customer> customerOpt = customerRepo.findById(id);
        if (customerOpt.isPresent()) {
            Customer customer = customerOpt.get();
            customer.setName(updatedCustomer.getName());
            customer.setPhone(updatedCustomer.getPhone());
            customer.setEmail(updatedCustomer.getEmail());
            if (updatedCustomer.getPassword() != null && !updatedCustomer.getPassword().isEmpty()) {
                customer.setPassword(updatedCustomer.getPassword());
            }
            return customerRepo.save(customer);
        }
        return null;
    }
}
