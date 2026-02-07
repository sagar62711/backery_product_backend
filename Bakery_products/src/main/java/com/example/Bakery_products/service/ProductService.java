package com.example.Bakery_products.service;


import java.util.List;
import com.example.Bakery_products.entity.*;

public interface ProductService {
    Product save(Product product);
    List<Product> getAll();
    Product getById(Long id);
    void delete(Long id);
}

