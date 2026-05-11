package com.househunting.kejahunter.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.househunting.kejahunter.entity.Property;
import com.househunting.kejahunter.service.PropertyService;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    // Landlord endpoint to add a house [cite: 210]
    @PostMapping("/add")
    public Property addProperty(@RequestBody Property property) {
        return propertyService.createProperty(property);
    }

    // Tenant endpoint to browse verified houses [cite: 88, 211]
    @GetMapping("/browse")
    public List<Property> getAllVerified() {
        return propertyService.getVerifiedProperties();
    }
}