package com.example.paymentservice.service;

import com.example.paymentservice.entity.Payment;

public interface PaymentService {
    Payment processPayment(Payment payment);
    Payment getPaymentById(Long id);
    Payment getPaymentByOrderId(Long orderId);
}
