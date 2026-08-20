package com.example.demo.service;

import com.example.demo.entity.Cart;

import java.util.List;

public interface CartService {

    Cart addToCart(Cart cart);

    List<Cart> getAllCartItems();

    List<Cart> getCartByUserId(Long userId);

    Cart getCartItem(Long id);

    Cart updateCart(Long id, Cart cart);

    void removeCartItem(Long id);

}