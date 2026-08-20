package com.example.demo.repository;

import com.example.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get all orders of a particular user
    List<Order> findByUserId(Long userId);

    // Get orders by status
    List<Order> findByStatus(String status);

    // Get orders by user and status
    List<Order> findByUserIdAndStatus(Long userId, String status);

    // Check if an order exists
    boolean existsById(Long id);
}