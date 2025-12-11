package com.example.prcatice.service;

import com.example.prcatice.model.Customer;
import com.example.prcatice.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
//    Spring 会自动帮你：
//  autowired
//    创建 CustomerRepository
//
//    创建 CustomerService
//
//    把 Repository 放进 Service
//
//    一切自动化完成
    @Autowired
    private CustomerRepository repository;

    public List<Customer> getAll(){
        return repository.findAll();
    }

    public void save(Customer customer){ repository.save(customer);
    }

    public Customer getById(int id){
        return repository.findById(id).orElse(null);
    }

    public void delete(int id){
        repository.deleteById(id);
    }

    public boolean exists(int customerNum){
        return repository.existsByCustomerNumber(customerNum);
    }
}
