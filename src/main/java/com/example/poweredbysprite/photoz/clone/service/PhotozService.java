package com.example.poweredbysprite.photoz.clone.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.poweredbysprite.photoz.clone.model.Photo;
import com.example.poweredbysprite.photoz.clone.repository.PhotozRepository;

//@Component
@Service
public class PhotozService {

    private final PhotozRepository photozRepository;

    public PhotozService(PhotozRepository photozRepository) {
        this.photozRepository = photozRepository;
    }

    public Iterable<Photo> get() {
        // TODO Auto-generated method stub
        return photozRepository.findAll();
    }

    public Photo get(Integer id) {
        // TODO Auto-generated method stub
        return photozRepository.findById(id).orElse(null);
    }

    public void remove(Integer id) {
        // TODO Auto-generated method stub
        photozRepository.deleteById(id);
    }

    public Photo save(String filename, String contentType, byte[] data) {
        // TODO Auto-generated method stub
        Photo photo = new Photo();
        photo.setContentType(contentType);
        photo.setFilename(filename);
        photo.setData(data);
        photozRepository.save(photo);
        return photo;
    }
    
}
