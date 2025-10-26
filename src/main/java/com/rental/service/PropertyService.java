package com.rental.service;

import com.rental.model.Property;
import com.rental.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {
    
    @Autowired
    private PropertyRepository propertyRepo;

    public List<Property> getAllProperties() {
        return propertyRepo.findAll();
    }

    public Property getPropertyById(String id) {
        return propertyRepo.findById(id).orElse(null);
    }
    
    public List<Property> getPropertiesByOwner(String ownerId) {
        return propertyRepo.findByOwnerId(ownerId);
    }
    
    public List<Property> getAvailableProperties() {
        return propertyRepo.findByStatus("Available");
    }
    
    public List<Property> getPropertiesByCity(String city) {
        return propertyRepo.findByCityAndStatus(city, "Available");
    }
    
    public List<Property> getPropertiesByType(String type) {
        return propertyRepo.findByPropertyType(type);
    }
    
    public List<Property> getPropertiesByPriceRange(Double minPrice, Double maxPrice) {
        return propertyRepo.findByPriceBetween(minPrice, maxPrice);
    }

    @Transactional
    public Property saveProperty(Property property) {
        if (property.getPropertyId() == null || property.getPropertyId().isEmpty()) {
            long count = propertyRepo.count();
            String propertyId = "P" + String.format("%03d", count + 1);
            property.setPropertyId(propertyId);
        }
        return propertyRepo.save(property);
    }

    @Transactional
    public void deleteProperty(String id) {
        propertyRepo.deleteById(id);
    }
    
    @Transactional
    public Property updatePropertyStatus(String propertyId, String status) {
        Property property = getPropertyById(propertyId);
        if (property != null) {
            property.setStatus(status);
            return propertyRepo.save(property);
        }
        return null;
    }
}