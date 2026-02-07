package com.example.Bakery_products.service;



import com.example.Bakery_products.dto.*;
import com.example.Bakery_products.dto.*;

public interface OrderService {
    OrderResponseDTO placeOrder(OrderRequestDTO request);
    
    OrderResponseDTO cancelOrder(Long orderId);

}

