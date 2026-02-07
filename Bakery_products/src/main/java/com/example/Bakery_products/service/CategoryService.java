package com.example.Bakery_products.service;

import java.util.List;
import com.example.Bakery_products.entity.Category;

public interface CategoryService {

    Category save(Category category);

    List<Category> getAll();

    Category getById(Long id);

    void delete(Long id);
}
