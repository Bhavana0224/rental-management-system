package com.rental.repository;

import com.rental.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    List<Payment> findByCustomerId(String customerId);
    List<Payment> findByPropertyId(String propertyId);
    List<Payment> findByAgreementId(String agreementId);
    List<Payment> findByPaymentDateBetween(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT SUM(p.totalAmount) FROM Payment p WHERE p.customerId = ?1")
    Double getTotalPaymentsByCustomer(String customerId);
}