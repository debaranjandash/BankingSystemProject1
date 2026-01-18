package com.example.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.bank.entity.Customer;
import com.example.bank.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Register
    @PostMapping("/register")
    public Customer register(@RequestBody Customer customer) {
        return customerService.registerCustomer(customer);
    }

    // Login
    @PostMapping("/login")
    public Customer login(@RequestParam String email, @RequestParam String password) {
        return customerService.login(email, password);
    }

    // Update Profile
    @PutMapping("/update/{id}")
    public Customer updateProfile(@PathVariable int id, @RequestBody Customer updatedCustomer) {
        return customerService.updateProfile(id, updatedCustomer);
    }
}
