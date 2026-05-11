package com.househunting.kejahunter.service;

import com.househunting.kejahunter.entity.Property;
import com.househunting.kejahunter.entity.VerificationStatus;
import com.househunting.kejahunter.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

    // Logic for Landlord to list a house [cite: 210]
    public Property createProperty(Property property) {
        return propertyRepository.save(property);
    }

    // Logic for Tenant to see verified houses only [cite: 211, 214]
    public List<Property> getVerifiedProperties() {
        return propertyRepository.findByVerificationStatus(VerificationStatus.VERIFIED);
    }

    // Search by location [cite: 89]
    public List<Property> searchByLocation(String location) {
        return propertyRepository.findByLocationNameContainingIgnoreCase(location);
    }
}