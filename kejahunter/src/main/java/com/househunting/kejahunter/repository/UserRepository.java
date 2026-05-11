package com.househunting.kejahunter.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.househunting.kejahunter.entity.User;

/**
 * This interface handles all database operations for the User entity.
 * By extending JpaRepository, Spring Boot gives you save(), findById(), 
 * and delete() methods without writing any SQL! 
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * This custom method helps during Login.
     * It looks for a user by their unique email address.
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Checks if an email already exists in the system.
     * Useful for preventing duplicate registrations.
     */
    Boolean existsByEmail(String email);
}