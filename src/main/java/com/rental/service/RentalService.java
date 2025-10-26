package com.rental.service;

import com.rental.model.RentalAgreement;
import com.rental.model.Property;
import com.rental.repository.RentalAgreementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RentalService {
    
    @Autowired
    private RentalAgreementRepository rentalRepo;
    
    @Autowired
    private PropertyService propertyService;

    public List<RentalAgreement> getAllRentals() {
        return rentalRepo.findAll();
    }

    public RentalAgreement getRentalById(String id) {
        return rentalRepo.findById(id).orElse(null);
    }
    
    public List<RentalAgreement> getRentalsByOwner(String ownerId) {
        return rentalRepo.findByOwnerId(ownerId);
    }
    
    public List<RentalAgreement> getRentalsByCustomer(String customerId) {
        return rentalRepo.findByCustomerId(customerId);
    }
    
    public List<RentalAgreement> getActiveRentals() {
        return rentalRepo.findByStatus("Active");
    }

    @Transactional
    public RentalAgreement createRental(RentalAgreement rental) {
        if (rental.getAgreementId() == null || rental.getAgreementId().isEmpty()) {
            long count = rentalRepo.count();
            String agreementId = "A" + String.format("%03d", count + 1);
            rental.setAgreementId(agreementId);
        }
        
        // Update property status to Rented
        propertyService.updatePropertyStatus(rental.getPropertyId(), "Rented");
        
        return rentalRepo.save(rental);
    }

    @Transactional
    public void deleteRental(String id) {
        RentalAgreement rental = getRentalById(id);
        if (rental != null) {
            // Update property status back to Available
            propertyService.updatePropertyStatus(rental.getPropertyId(), "Available");
            rentalRepo.deleteById(id);
        }
    }
    
    @Transactional
    public RentalAgreement updateRentalStatus(String agreementId, String status) {
        RentalAgreement rental = getRentalById(agreementId);
        if (rental != null) {
            rental.setStatus(status);
            if (status.equals("Expired") || status.equals("Terminated")) {
                // Update property status back to Available
                propertyService.updatePropertyStatus(rental.getPropertyId(), "Available");
            }
            return rentalRepo.save(rental);
        }
        return null;
    }
}