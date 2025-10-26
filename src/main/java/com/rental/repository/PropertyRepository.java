package com.rental.repository;

import com.rental.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, String> {
    List<Property> findByOwnerId(String ownerId);
    List<Property> findByStatus(String status);
    List<Property> findByCity(String city);
    List<Property> findByPropertyType(String propertyType);
    List<Property> findByCityAndStatus(String city, String status);
    List<Property> findByPriceBetween(Double minPrice, Double maxPrice);
}