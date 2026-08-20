package com.example.demo.repository;

import com.example.demo.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Get all reviews of a product
    List<Review> findByProductId(Long productId);

    // Get all reviews given by a user
    List<Review> findByUserId(Long userId);

    // Check if a user has already reviewed a product
    Review findByUserIdAndProductId(Long userId, Long productId);

    // Get reviews by rating
    List<Review> findByRating(Integer rating);
}