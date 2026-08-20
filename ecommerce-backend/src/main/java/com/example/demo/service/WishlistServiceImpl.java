package com.example.demo.service;

import com.example.demo.entity.Wishlist;
import com.example.demo.exception.WishlistNotFoundException;
import com.example.demo.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistServiceImpl implements WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    // Add Item to Wishlist
    @Override
    public Wishlist addToWishlist(Wishlist wishlist) {

        // Check if the product already exists in the user's wishlist
        Wishlist existingWishlist = wishlistRepository.findByUserIdAndProductId(
                wishlist.getUserId(),
                wishlist.getProductId());

        if (existingWishlist != null) {
            return existingWishlist;
        }

        return wishlistRepository.save(wishlist);
    }

    // Get All Wishlist Items
    @Override
    public List<Wishlist> getAllWishlistItems() {
        return wishlistRepository.findAll();
    }

    // Get Wishlist Item By ID
    @Override
    public Wishlist getWishlistById(Long id) {

        return wishlistRepository.findById(id)
                .orElseThrow(() ->
                        new WishlistNotFoundException(
                                "Wishlist item not found with ID: " + id));
    }

    // Get Wishlist Items By User ID
    @Override
    public List<Wishlist> getWishlistByUserId(Long userId) {
        return wishlistRepository.findByUserId(userId);
    }

    // Delete Wishlist Item
    @Override
    public void deleteWishlist(Long id) {

        Wishlist existingWishlist = wishlistRepository.findById(id)
                .orElseThrow(() ->
                        new WishlistNotFoundException(
                                "Wishlist item not found with ID: " + id));

        wishlistRepository.delete(existingWishlist);
    }
}