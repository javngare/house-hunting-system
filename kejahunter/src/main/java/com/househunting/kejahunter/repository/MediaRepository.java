package com.househunting.kejahunter.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.househunting.kejahunter.entity.Media;

@Repository
public interface MediaRepository extends JpaRepository<Media, Integer> {
    
    // Fetch all photos/videos for a specific house
    List<Media> findByPropertyPropertyId(Integer propertyId);
}