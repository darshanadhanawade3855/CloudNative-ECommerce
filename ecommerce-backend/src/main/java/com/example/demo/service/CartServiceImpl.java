package com.example.demo.service;

import com.example.demo.entity.Cart;
import com.example.demo.exception.CartNotFoundException;
import com.example.demo.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    // Add Item to Cart
    @Override
    public Cart addToCart(Cart cart) {
        return cartRepository.save(cart);
    }

    // Get All Cart Items
    @Override
    public List<Cart> getAllCartItems() {
        return cartRepository.findAll();
    }

    // Get Cart Items by User ID
    @Override
    public List<Cart> getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    // Get Cart Item by ID
    @Override
    public Cart getCartItem(Long id) {

        return cartRepository.findById(id)
                .orElseThrow(() ->
                        new CartNotFoundException("Cart item not found with ID: " + id));
    }

    // Update Cart Item
    @Override
    public Cart updateCart(Long id, Cart cart) {

        Cart existingCart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new CartNotFoundException("Cart item not found with ID: " + id));

        existingCart.setUserId(cart.getUserId());
        existingCart.setProductId(cart.getProductId());
        existingCart.setQuantity(cart.getQuantity());

        return cartRepository.save(existingCart);
    }

    // Remove Cart Item
    @Override
    public void removeCartItem(Long id) {

        Cart existingCart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new CartNotFoundException("Cart item not found with ID: " + id));

        cartRepository.delete(existingCart);
    }
}