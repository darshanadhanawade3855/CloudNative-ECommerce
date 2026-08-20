package com.example.demo.service;

import com.example.demo.entity.Review;
import com.example.demo.exception.ReviewNotFoundException;
import com.example.demo.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    // Add Review
    @Override
    public Review addReview(Review review) {

        // Check if the user has already reviewed this product
        Review duplicateReview = reviewRepository.findByUserIdAndProductId(
                review.getUserId(),
                review.getProductId());

        if (duplicateReview != null) {
            return duplicateReview;
        }

        return reviewRepository.save(review);
    }

    // Get All Reviews
    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    // Get Review By ID
    @Override
    public Review getReviewById(Long id) {

        return reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ReviewNotFoundException("Review not found with ID: " + id));
    }

    // Get Reviews By Product ID
    @Override
    public List<Review> getReviewsByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    // Get Reviews By User ID
    @Override
    public List<Review> getReviewsByUserId(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

    // Delete Review
    @Override
    public void deleteReview(Long id) {

        Review existingReview = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ReviewNotFoundException("Review not found with ID: " + id));

        reviewRepository.delete(existingReview);
    }
}