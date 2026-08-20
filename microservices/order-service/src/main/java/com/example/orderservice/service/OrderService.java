package com.example.orderservice.service;

import com.example.orderservice.dto.OrderResponseDTO;
import com.example.orderservice.entity.Order;

public interface OrderService {
    OrderResponseDTO createOrder(Order order);
    OrderResponseDTO getOrderById(Long id);
}
