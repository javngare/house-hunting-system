package com.househunting.kejahunter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Represents the 'media' table in your ERD.
 * This stores the links to property photos and virtual tours.
 */
@Entity
@Table(name = "media")
@Data
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer mediaId;

    // Relationship: One Property can have many media files
    @ManyToOne
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    // Maps to ENUM in your ERD (IMAGE, VIDEO, VR_TOUR)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MediaType mediaType;

    // URL from your Cloudinary API integration 
    @Column(nullable = false, length = 255)
    private String url;
}
