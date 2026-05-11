package com.househunting.kejahunter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.househunting.kejahunter.entity.Review;
import com.househunting.kejahunter.repository.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    public Review saveReview(Review review) {
        // Logic could be added here to ensure only tenants who have 
        // interacted with a property can leave a review.
        return reviewRepository.save(review);
    }

    public List<Review> getReviewsForProperty(Integer propertyId) {
        return reviewRepository.findByPropertyPropertyId(propertyId);
    }
}
