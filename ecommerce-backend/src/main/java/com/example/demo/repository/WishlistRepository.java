package com.example.demo.repository;

import com.example.demo.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    // Get wishlist items by user
    List<Wishlist> findByUserId(Long userId);

    // Get wishlist items by product
    List<Wishlist> findByProductId(Long productId);

    // Check if a product already exists in user's wishlist
    Wishlist findByUserIdAndProductId(Long userId, Long productId);
}