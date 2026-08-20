package com.example.demo.service;

import com.example.demo.entity.Order;

import java.util.List;

public interface OrderService {

    // Place a new order
    Order placeOrder(Order order);

    // Get all orders
    List<Order> getAllOrders();

    // Get order by ID
    Order getOrderById(Long id);

    // Get orders by user
    List<Order> getOrdersByUserId(Long userId);

    // Update order status
    Order updateOrderStatus(Long id, String status);

    // Delete order
    void deleteOrder(Long id);
}