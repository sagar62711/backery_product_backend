package com.example.Bakery_products.dto;


import lombok.Data;
import java.util.List;

@Data
public class OrderRequestDTO {
    private Long customerId;
    private List<OrderItemRequestDTO> items;
    private String paymentMethod;

}

