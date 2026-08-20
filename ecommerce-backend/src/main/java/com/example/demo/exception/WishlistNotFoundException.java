package com.example.demo.exception;

public class WishlistNotFoundException extends RuntimeException {

    public WishlistNotFoundException() {
        super();
    }

    public WishlistNotFoundException(String message) {
        super(message);
    }
}