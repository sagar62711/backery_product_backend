package com.example.Bakery_products.service.impl;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import com.example.Bakery_products.dto.OrderRequestDTO;
import com.example.Bakery_products.dto.OrderResponseDTO;
import com.example.Bakery_products.dto.OrderItemRequestDTO;
import com.example.Bakery_products.entity.*;
import com.example.Bakery_products.exception.InvalidPaymentException;
import com.example.Bakery_products.exception.InvalidPaymentException;
import com.example.Bakery_products.exception.ResourceNotFoundException;
import com.example.Bakery_products.respository.*;
import com.example.Bakery_products.service.OrderService;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO request) {

        // 1️⃣ Fetch Customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        // 2️⃣ Prevent Duplicate Order
        Optional<Order> lastOrder =
                orderRepository.findTopByCustomer_IdOrderByOrderDateDesc(customer.getId());

        if (lastOrder.isPresent()) {

            Order previous = lastOrder.get();

            boolean sameItems = previous.getOrderItems().size() == request.getItems().size();

            if (sameItems) {
                for (int i = 0; i < previous.getOrderItems().size(); i++) {

                    OrderItem oldItem = previous.getOrderItems().get(i);
                    OrderItemRequestDTO newItem = request.getItems().get(i);

                    if (!oldItem.getProduct().getId().equals(newItem.getProductId()) ||
                        !oldItem.getQuantity().equals(newItem.getQuantity())) {

                        sameItems = false;
                        break;
                    }
                }

                if (sameItems) {
                    throw new RuntimeException("Exact same order already placed.");
                }
            }
        }


        // 3️⃣ 🔥 PAYMENT VALIDATION (INSERTED HERE)

        if (request.getPaymentMethod() == null ||
                (!request.getPaymentMethod().equalsIgnoreCase("COD") &&
                 !request.getPaymentMethod().equalsIgnoreCase("UPI"))) {

        	throw new InvalidPaymentException("Invalid payment method. Only COD and UPI allowed.");

        }

        // 4️⃣ 🔥 Simulate Payment Gateway

        boolean paymentSuccess = true; // simulate payment success

        if (!paymentSuccess) {
            throw new RuntimeException("Payment failed");
        }

        // 5️⃣ Now create order ONLY after payment success

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;
        List<String> productNames = new ArrayList<>();

        for (OrderItemRequestDTO itemDTO : request.getItems()) {

            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            if (product.getQuantity() < itemDTO.getQuantity()) {
                throw new RuntimeException("Not enough stock for product: " + product.getName());
            }

            // Reduce stock
            product.setQuantity(product.getQuantity() - itemDTO.getQuantity());
            productRepository.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDTO.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItems.add(orderItem);

            totalAmount += product.getPrice() * itemDTO.getQuantity();
            productNames.add(product.getName());
        }

        order.setOrderItems(orderItems);
        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        return OrderResponseDTO.builder()
                .orderId(savedOrder.getId())
                .orderDate(savedOrder.getOrderDate())
                .totalAmount(savedOrder.getTotalAmount())
                .status(savedOrder.getStatus())
                .products(productNames)
                .build();
    }


    
    @Override
    @Transactional
    public OrderResponseDTO cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getStatus().equals("CANCELLED")) {
            throw new RuntimeException("Order already cancelled");
        }

        // restore stock
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setQuantity(product.getQuantity() + item.getQuantity());
            productRepository.save(product);
        }

        order.setStatus("CANCELLED");
        orderRepository.save(order);

        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .orderDate(order.getOrderDate())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .build();
    }

}
