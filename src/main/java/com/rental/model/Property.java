package com.rental.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "property")
public class Property {
    
    @Id
    @Column(name = "property_id", length = 10)
    private String propertyId;
    
    @Column(name = "owner_id", nullable = false, length = 10)
    private String ownerId;
    
    @Column(name = "price", nullable = false)
    private Double price;
    
    @Column(name = "address", nullable = false, length = 255)
    private String address;
    
    @Column(name = "city", length = 100)
    private String city;
    
    @Column(name = "locality", length = 100)
    private String locality;
    
    @Column(name = "property_type", length = 50)
    private String propertyType; // Residential, Commercial
    
    @Column(name = "sq_feet")
    private Integer sqFeet;
    
    @Column(name = "bedrooms")
    private Integer bedrooms;
    
    @Column(name = "bathrooms")
    private Integer bathrooms;
    
    @Column(name = "description", length = 1000)
    private String description;
    
    @Column(name = "status", length = 20)
    private String status = "Available"; // Available, Rented, Maintenance
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    // Constructors
    public Property() {}
    
    public Property(String propertyId, String ownerId, Double price, 
                   String address, String city, String locality) {
        this.propertyId = propertyId;
        this.ownerId = ownerId;
        this.price = price;
        this.address = address;
        this.city = city;
        this.locality = locality;
    }
    
    // Getters and Setters
    public String getPropertyId() { return propertyId; }
    public void setPropertyId(String propertyId) { this.propertyId = propertyId; }
    
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getLocality() { return locality; }
    public void setLocality(String locality) { this.locality = locality; }
    
    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
    
    public Integer getSqFeet() { return sqFeet; }
    public void setSqFeet(Integer sqFeet) { this.sqFeet = sqFeet; }
    
    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    
    public Integer getBathrooms() { return bathrooms; }
    public void setBathrooms(Integer bathrooms) { this.bathrooms = bathrooms; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}