package com.example.orderservice.dto;

import lombok.Data;

@Data
public class OrderResponseDTO {
    private Long orderId;
    private UserDTO user;
    private ProductDTO product;
    private Integer quantity;
    private Double totalPrice;
    private String status;
}
