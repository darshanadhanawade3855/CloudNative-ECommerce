package com.example.orderservice.dto;
import lombok.Data;
@Data
public class PaymentDTO {
    private Long id;
    private Long orderId;
    private Double amount;
    private String paymentStatus;
    private String transactionId;
}
