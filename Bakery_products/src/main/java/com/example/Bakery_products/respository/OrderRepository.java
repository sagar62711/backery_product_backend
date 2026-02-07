package com.example.Bakery_products.respository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Bakery_products.entity.*;

import java.time.LocalDateTime;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

	Optional<Order> findTopByCustomer_IdOrderByOrderDateDesc(Long customerId);

}

