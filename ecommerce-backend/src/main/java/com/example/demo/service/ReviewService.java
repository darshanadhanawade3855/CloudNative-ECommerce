package com.example.demo.service;

import com.example.demo.entity.Review;

import java.util.List;

public interface ReviewService {

    // Add Review
    Review addReview(Review review);

    // Get All Reviews
    List<Review> getAllReviews();

    // Get Review By Id
    Review getReviewById(Long id);

    // Get Reviews By Product
    List<Review> getReviewsByProductId(Long productId);

    // Get Reviews By User
    List<Review> getReviewsByUserId(Long userId);

    // Delete Review
    void deleteReview(Long id);
}