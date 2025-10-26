package com.rental.service;

import com.rental.model.Payment;
import com.rental.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepo;

    public List<Payment> getAllPayments() {
        return paymentRepo.findAll();
    }

    public Payment getPaymentById(String id) {
        return paymentRepo.findById(id).orElse(null);
    }
    
    public List<Payment> getPaymentsByCustomer(String customerId) {
        return paymentRepo.findByCustomerId(customerId);
    }
    
    public List<Payment> getPaymentsByProperty(String propertyId) {
        return paymentRepo.findByPropertyId(propertyId);
    }
    
    public List<Payment> getPaymentsByAgreement(String agreementId) {
        return paymentRepo.findByAgreementId(agreementId);
    }
    
    public List<Payment> getPaymentsByDateRange(LocalDate startDate, LocalDate endDate) {
        return paymentRepo.findByPaymentDateBetween(startDate, endDate);
    }
    
    public Double getTotalPaymentsByCustomer(String customerId) {
        Double total = paymentRepo.getTotalPaymentsByCustomer(customerId);
        return total != null ? total : 0.0;
    }

    @Transactional
    public Payment createPayment(Payment payment) {
        if (payment.getPaymentId() == null || payment.getPaymentId().isEmpty()) {
            long count = paymentRepo.count();
            String paymentId = "PM" + String.format("%03d", count + 1);
            payment.setPaymentId(paymentId);
        }
        
        // Calculate total amount
        Double total = payment.getAmount();
        if (payment.getMaintenanceAmount() != null) {
            total += payment.getMaintenanceAmount();
        }
        payment.setTotalAmount(total);
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus("Completed");
        
        return paymentRepo.save(payment);
    }

    @Transactional
    public void deletePayment(String id) {
        paymentRepo.deleteById(id);
    }
}