package com.example.Bakery_products.respository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Bakery_products.entity.*;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
