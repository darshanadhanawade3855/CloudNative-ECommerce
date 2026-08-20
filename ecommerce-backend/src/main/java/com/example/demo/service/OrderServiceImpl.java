package com.example.demo.service;

import com.example.demo.entity.Order;
import com.example.demo.exception.OrderNotFoundException;
import com.example.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // Place Order
    @Override
    public Order placeOrder(Order order) {

        // Set current date and time
        order.setOrderDate(LocalDateTime.now());

        // Set default status if not provided
        if (order.getStatus() == null || order.getStatus().isBlank()) {
            order.setStatus("PLACED");
        }

        return orderRepository.save(order);
    }

    // Get All Orders
    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order By ID
    @Override
    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with ID: " + id));
    }

    // Get Orders By User ID
    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // Update Order Status
    @Override
    public Order updateOrderStatus(Long id, String status) {

        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with ID: " + id));

        existingOrder.setStatus(status);

        return orderRepository.save(existingOrder);
    }

    // Delete Order
    @Override
    public void deleteOrder(Long id) {

        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with ID: " + id));

        orderRepository.delete(existingOrder);
    }
}