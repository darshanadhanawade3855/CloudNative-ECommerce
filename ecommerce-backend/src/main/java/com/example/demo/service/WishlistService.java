package com.example.demo.service;

import com.example.demo.entity.Wishlist;

import java.util.List;

public interface WishlistService {

    // Add Product to Wishlist
    Wishlist addToWishlist(Wishlist wishlist);

    // Get All Wishlist Items
    List<Wishlist> getAllWishlistItems();

    // Get Wishlist Item By Id
    Wishlist getWishlistById(Long id);

    // Get Wishlist By User
    List<Wishlist> getWishlistByUserId(Long userId);

    // Delete Wishlist Item
    void deleteWishlist(Long id);
}