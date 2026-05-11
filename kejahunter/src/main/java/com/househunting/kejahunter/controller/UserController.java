package com.househunting.kejahunter.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.househunting.kejahunter.entity.User;
import com.househunting.kejahunter.service.UserService;

/**
 * This REST Controller handles web requests for User Registration.
 * It connects your Bootstrap frontend to your Service Layer.
 */
@RestController
@RequestMapping("/api/users") // Base URL for all user-related requests
public class UserController {
    
    @Autowired
    private UserService userService;

    /**
     * Endpoint to register a new Landlord or Tenant.
     * Maps to your functional requirement for user registration.
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            // Send the user data to the Service Layer for business logic.
            User savedUser = userService.registerUser(user);
            return ResponseEntity.ok("User registered successfully with ID: " + savedUser.getUserId());
        } catch (Exception e) {
            // Handle cases like duplicate emails or validation errors.
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
