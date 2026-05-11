package com.househunting.kejahunter.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.househunting.kejahunter.entity.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {
    
    // Find all reviews for a specific property to show on the property page
    List<Review> findByPropertyPropertyId(Integer propertyId);
}
