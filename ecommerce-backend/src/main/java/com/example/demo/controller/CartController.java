package com.example.demo.controller;

import com.example.demo.entity.Cart;
import com.example.demo.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // ==========================
    // ADD Item to Cart
    // ==========================
    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    // ==========================
    // GET All Cart Items
    // ==========================
    @GetMapping
    public List<Cart> getCartItems() {
        return cartService.getAllCartItems();
    }

    // ==========================
    // GET Cart Item By ID
    // ==========================
    @GetMapping("/{id}")
    public Cart getCartItem(@PathVariable Long id) {
        return cartService.getCartItem(id);
    }

    // ==========================
    // GET Cart Items By User ID
    // ==========================
    @GetMapping("/user/{userId}")
    public List<Cart> getCartByUser(@PathVariable Long userId) {
        return cartService.getCartByUserId(userId);
    }

    // ==========================
    // UPDATE Cart Item
    // ==========================
    @PutMapping("/{id}")
    public Cart updateCart(@PathVariable Long id,
                           @RequestBody Cart cart) {
        return cartService.updateCart(id, cart);
    }

    // ==========================
    // REMOVE Cart Item
    // ==========================
    @DeleteMapping("/{id}")
    public void removeFromCart(@PathVariable Long id) {
        cartService.removeCartItem(id);
    }
}