package com.example.prcatice.repository;

import com.example.prcatice.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    boolean existsByCustomerNumber(int customerNumber);
//    check dupicate customerNumber
}
