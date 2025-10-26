package com.rental.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "owner")
public class Owner {
    
    @Id
    @Column(name = "owner_id", length = 10)
    private String ownerId;
    
    @Column(name = "owner_name", nullable = false, length = 100)
    private String ownerName;
    
    @Column(name = "contact_number", nullable = false, length = 15)
    private String contactNumber;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "address", length = 255)
    private String address;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    // Constructors
    public Owner() {}
    
    public Owner(String ownerId, String ownerName, String contactNumber) {
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.contactNumber = contactNumber;
    }
    
    // Getters and Setters
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}