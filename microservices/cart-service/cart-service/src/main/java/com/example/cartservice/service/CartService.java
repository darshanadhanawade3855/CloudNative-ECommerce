package com.example.cartservice.service;

import com.example.cartservice.entity.CartItem;
import java.util.List;

public interface CartService {
    List<CartItem> getCartByUserId(Long userId);
    CartItem addToCart(CartItem cartItem);
    CartItem updateQuantity(Long id, Integer quantity);
    void removeFromCart(Long id);
    void clearCart(Long userId);
}
