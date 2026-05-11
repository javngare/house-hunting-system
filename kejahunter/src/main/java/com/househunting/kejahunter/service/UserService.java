package com.househunting.kejahunter.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.househunting.kejahunter.entity.User;
import com.househunting.kejahunter.entity.UserRole;
import com.househunting.kejahunter.repository.UserRepository;

/**
 * The Service Layer handles the business logic of the House Hunting System.
 * It acts as a bridge between the Controller (Web) and the Repository (Database)[cite: 209].
 */
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    // We will use this to encrypt passwords before saving them.
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Logic to register a new user (Tenant or Landlord)[cite: 210, 211].
     */
    public User registerUser(User user) {
        // 1. Check if the email is already in use[cite: 214].
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email is already registered!");
        }

        // 2. Hash the password for security (SSL/TLS and Data Protection).
        String encodedPassword = passwordEncoder.encode(user.getPasswordHash());
        user.setPasswordHash(encodedPassword);

        // 3. Set default values like Trust Score or KYC status if not provided[cite: 221, 222].
        if (user.getRole() == null) {
            user.setRole(UserRole.TENANT); // Default to Tenant[cite: 208, 211].
        }

        // 4. Save to MySQL database[cite: 225].
        return userRepository.save(user);
    }

    /**
     * Finds a user by email for login purposes.
     */
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
