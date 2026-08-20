package com.example.demo.repository;

import com.example.demo.entity.Payment;
import com.example.demo.entity.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Get all payments of a user
    List<Payment> findByUserId(Long userId);

    // Get payment by Order ID
    Payment findByOrderId(Long orderId);

    // Get payments by status
    List<Payment> findByPaymentStatus(PaymentStatus paymentStatus);

    // Get payments by payment method
    List<Payment> findByPaymentMethod(String paymentMethod);

    // Find payment by transaction ID
    Payment findByTransactionId(String transactionId);

}