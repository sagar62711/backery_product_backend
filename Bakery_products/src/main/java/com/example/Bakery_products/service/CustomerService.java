package com.example.Bakery_products.service;

import java.util.List;
import com.example.Bakery_products.entity.Customer;

public interface CustomerService {

    Customer save(Customer customer);

    List<Customer> getAll();

    Customer getById(Long id);

    void delete(Long id);
}
