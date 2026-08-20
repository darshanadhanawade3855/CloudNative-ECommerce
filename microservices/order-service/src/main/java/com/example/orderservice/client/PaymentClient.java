package com.example.orderservice.client;
import com.example.orderservice.dto.PaymentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentClient {
    @GetMapping("/api/payments/order/{orderId}")
    PaymentDTO getPaymentByOrderId(@PathVariable("orderId") Long orderId);
}
