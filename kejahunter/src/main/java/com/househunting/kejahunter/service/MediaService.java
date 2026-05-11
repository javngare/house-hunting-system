package com.househunting.kejahunter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.househunting.kejahunter.entity.Media;
import com.househunting.kejahunter.repository.MediaRepository;

@Service
public class MediaService {

    @Autowired
    private MediaRepository mediaRepository;

    public Media saveMedia(Media media) {
        return mediaRepository.save(media);
    }

    public List<Media> getMediaByProperty(Integer propertyId) {
        return mediaRepository.findByPropertyPropertyId(propertyId);
    }
}