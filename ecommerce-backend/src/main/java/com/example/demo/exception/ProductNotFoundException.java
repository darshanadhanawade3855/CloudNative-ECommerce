package com.example.demo.exception;

public class ProductNotFoundException extends RuntimeException {

    // Default Constructor
    public ProductNotFoundException() {
        super();
    }

    // Parameterized Constructor
    public ProductNotFoundException(String message) {
        super(message);
    }
}