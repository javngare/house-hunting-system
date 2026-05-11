package com.househunting.kejahunter.entity;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * This class represents the 'users' table in your ERD.
 * It handles Landlords, Tenants, and Admins.
 */
@Entity
@Table(name = "users")
@Data // This Lombok annotation generates Getters and Setters automatically
public class User {// Primary Key: user_id INT 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    // User's Full Name: VARCHAR(100) 
    @Column(nullable = false, length = 100)
    private String fullName;

    // Email used for login: VARCHAR(100) 
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Hashed password for security: VARCHAR(255) 
    @Column(nullable = false)
    private String passwordHash;

    // Role: ENUM (LANDLORD, TENANT, ADMIN) [cite: 208, 222]
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    // National ID for verification: VARCHAR(20) 
    private String idNumber;

    // KYC Status: 1 for Verified, 0 for Unverified 
    private Boolean kycStatus = false;

    // URL to the uploaded ID photo 
    private String nationalIdUrl;

    // Trust Score for system reliability 
    private Integer trustScore = 0;

    // Automatically set the registration date 
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /**
     * This method runs automatically before the user is saved to the database.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    
}
