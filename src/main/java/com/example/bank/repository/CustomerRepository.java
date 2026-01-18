package com.example.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bank.entity.Customer;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByEmail(String email);
}
