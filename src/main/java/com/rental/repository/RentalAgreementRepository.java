package com.rental.repository;

import com.rental.model.RentalAgreement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RentalAgreementRepository extends JpaRepository<RentalAgreement, String> {
    List<RentalAgreement> findByOwnerId(String ownerId);
    List<RentalAgreement> findByCustomerId(String customerId);
    List<RentalAgreement> findByPropertyId(String propertyId);
    List<RentalAgreement> findByStatus(String status);
}