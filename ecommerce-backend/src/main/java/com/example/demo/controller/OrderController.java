package com.example.demo.controller;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // ==========================
    // PLACE ORDER
    // ==========================
    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }

    // ==========================
    // GET ALL ORDERS
    // ==========================
    @GetMapping
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }

    // ==========================
    // GET ORDER BY ID
    // ==========================
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // ==========================
    // GET ORDERS BY USER ID
    // ==========================
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUserId(@PathVariable Long userId) {
        return orderService.getOrdersByUserId(userId);
    }

    // ==========================
    // UPDATE ORDER
    // ==========================
    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id,
                             @RequestParam String status) {

        return orderService.updateOrderStatus(id, status);
    }

    // ==========================
    // CANCEL ORDER
    // ==========================
    @DeleteMapping("/{id}")
    public void cancelOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}