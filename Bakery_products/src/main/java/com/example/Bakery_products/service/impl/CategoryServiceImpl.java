package com.example.Bakery_products.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.Bakery_products.entity.Category;
import com.example.Bakery_products.exception.ResourceNotFoundException;
import com.example.Bakery_products.respository.CategoryRepository;
import com.example.Bakery_products.service.CategoryService;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;

    @Override
    public Category save(Category category) {
        return repository.save(category);
    }

    @Override
    public List<Category> getAll() {
        return repository.findAll();
    }

    @Override
    public Category getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
