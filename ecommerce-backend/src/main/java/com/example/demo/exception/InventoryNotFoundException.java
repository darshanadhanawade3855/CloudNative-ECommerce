package com.example.demo.exception;

public class InventoryNotFoundException extends RuntimeException {

    public InventoryNotFoundException() {
        super();
    }

    public InventoryNotFoundException(String message) {
        super(message);
    }
}