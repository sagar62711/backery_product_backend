package com.example.Bakery_products.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.example.Bakery_products.dto.OrderRequestDTO;
import com.example.Bakery_products.dto.OrderResponseDTO;
import com.example.Bakery_products.entity.Order;
import com.example.Bakery_products.respository.*;
import com.example.Bakery_products.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;  // 👈 inject this

    @PostMapping
    public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO request) {
        return orderService.placeOrder(request);
    }

    @GetMapping
    public Page<Order> getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return orderRepository.findAll(PageRequest.of(page, size)); // 👈 use object
    }
    
    @PutMapping("/cancel/{id}")
    public OrderResponseDTO cancelOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }

}
