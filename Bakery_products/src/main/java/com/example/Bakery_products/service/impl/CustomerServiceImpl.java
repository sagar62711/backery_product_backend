package com.example.Bakery_products.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.Bakery_products.entity.Customer;
import com.example.Bakery_products.exception.ResourceNotFoundException;
import com.example.Bakery_products.respository.CustomerRepository;
import com.example.Bakery_products.service.CustomerService;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    @Override
    public Customer save(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public List<Customer> getAll() {
        return repository.findAll();
    }

    @Override
    public Customer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
