package com.rental.controller;

import com.rental.model.Payment;
import com.rental.model.RentalAgreement;
import com.rental.model.User;
import com.rental.service.PaymentService;
import com.rental.service.RentalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/payments")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private RentalService rentalService;
    
    @GetMapping
    public String listPayments(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        List<Payment> payments;
        if ("CUSTOMER".equals(user.getUserType())) {
            payments = paymentService.getPaymentsByCustomer(user.getLinkedId());
        } else {
            payments = paymentService.getAllPayments();
        }
        
        model.addAttribute("payments", payments);
        model.addAttribute("userType", user.getUserType());
        return "payments";
    }
    
    @GetMapping("/make/{agreementId}")
    public String makePaymentForm(@PathVariable String agreementId,
                                 HttpSession session,
                                 Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"CUSTOMER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        RentalAgreement rental = rentalService.getRentalById(agreementId);
        if (rental == null) {
            return "redirect:/rentals?error=Rental not found";
        }
        
        Payment payment = new Payment();
        payment.setAgreementId(agreementId);
        payment.setCustomerId(user.getLinkedId());
        payment.setPropertyId(rental.getPropertyId());
        payment.setAmount(rental.getMonthlyRent());
        
        model.addAttribute("payment", payment);
        model.addAttribute("rental", rental);
        return "make-payment";
    }
    
    @PostMapping("/make")
    public String makePayment(@ModelAttribute Payment payment,
                             HttpSession session,
                             Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"CUSTOMER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        try {
            payment.setCustomerId(user.getLinkedId());
            paymentService.createPayment(payment);
            return "redirect:/payments?success=Payment made successfully";
        } catch (Exception e) {
            model.addAttribute("error", "Payment failed: " + e.getMessage());
            return "make-payment";
        }
    }
}