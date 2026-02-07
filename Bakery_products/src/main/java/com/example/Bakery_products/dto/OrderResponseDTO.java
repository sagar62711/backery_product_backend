package com.example.Bakery_products.dto;


import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderResponseDTO {

    private Long orderId;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private String status;
    private List<String> products;
}
