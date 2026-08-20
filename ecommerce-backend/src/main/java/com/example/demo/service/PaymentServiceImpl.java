package com.example.demo.service;

import com.example.demo.entity.Payment;
import com.example.demo.entity.PaymentStatus;
import com.example.demo.exception.PaymentNotFoundException;
import com.example.demo.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Make Payment
    @Override
    public Payment makePayment(Payment payment) {

        // Set current payment date
        payment.setPaymentDate(LocalDateTime.now());

        // Set default payment status
        if (payment.getPaymentStatus() == null) {
            payment.setPaymentStatus(PaymentStatus.PENDING);
        }

        // Generate unique transaction ID
        payment.setTransactionId(UUID.randomUUID().toString());

        return paymentRepository.save(payment);
    }

    // Get All Payments
    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get Payment By ID
    @Override
    public Payment getPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found with ID: " + id));
    }

    // Get Payments By User ID
    @Override
    public List<Payment> getPaymentsByUserId(Long userId) {
        return paymentRepository.findByUserId(userId);
    }

    // Get Payment By Order ID
    @Override
    public Payment getPaymentByOrderId(Long orderId) {

        Payment payment = paymentRepository.findByOrderId(orderId);

        if (payment == null) {
            throw new PaymentNotFoundException(
                    "Payment not found for Order ID: " + orderId);
        }

        return payment;
    }

    // Update Payment Status
    @Override
    public Payment updatePaymentStatus(Long id, PaymentStatus paymentStatus) {

        Payment existingPayment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found with ID: " + id));

        existingPayment.setPaymentStatus(paymentStatus);

        return paymentRepository.save(existingPayment);
    }

    // Delete Payment
    @Override
    public void deletePayment(Long id) {

        Payment existingPayment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found with ID: " + id));

        paymentRepository.delete(existingPayment);
    }
}