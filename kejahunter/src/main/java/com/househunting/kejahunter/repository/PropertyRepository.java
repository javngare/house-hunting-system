package com.househunting.kejahunter.repository;

import com.househunting.kejahunter.entity.VerificationStatus;
import com.househunting.kejahunter.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Integer> {
    
    // Find verified houses for the Tenant search [cite: 88, 211]
    List<Property> findByVerificationStatus(VerificationStatus status);
    
    // Filter by location for the Search Objective [cite: 89]
    List<Property> findByLocationNameContainingIgnoreCase(String location);
}