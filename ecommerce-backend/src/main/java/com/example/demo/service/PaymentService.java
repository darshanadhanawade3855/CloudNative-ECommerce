package com.example.demo.service;

import com.example.demo.entity.Payment;
import com.example.demo.entity.PaymentStatus;

import java.util.List;

public interface PaymentService {

    // Make Payment
    Payment makePayment(Payment payment);

    // Get All Payments
    List<Payment> getAllPayments();

    // Get Payment By Id
    Payment getPaymentById(Long id);

    // Get Payments By User
    List<Payment> getPaymentsByUserId(Long userId);

    // Get Payment By Order
    Payment getPaymentByOrderId(Long orderId);

    // Update Payment Status
    Payment updatePaymentStatus(Long id, PaymentStatus paymentStatus);

    // Delete Payment
    void deletePayment(Long id);
}