package com.househunting.kejahunter.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Represents the 'reviews' table in your ERD. 
 * This allows tenants to rate and comment on verified listings.
 */
@Entity
@Table(name = "reviews")
@Data
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reviewId;

    // Link to the Property being reviewed
    @ManyToOne
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    // Link to the Tenant (User) who wrote the review
    @ManyToOne
    @JoinColumn(name = "tenant_id", nullable = false)
    private User tenant;

    // Numerical rating (e.g., 1 to 5)
    @Column(nullable = false)
    private Integer rating;

    // The written feedback
    @Column(columnDefinition = "TEXT")
    private String comment;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
