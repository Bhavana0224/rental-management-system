package com.rental.controller;

import com.rental.model.User;
import com.rental.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    
    @Autowired
    private PropertyService propertyService;
    
    @Autowired
    private RentalService rentalService;
    
    @Autowired
    private PaymentService paymentService;
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("userName", user.getFullName());
        model.addAttribute("userType", user.getUserType());
        model.addAttribute("linkedId", user.getLinkedId());
        
        if ("OWNER".equals(user.getUserType())) {
            // Owner-specific statistics
            int propertyCount = propertyService.getPropertiesByOwner(user.getLinkedId()).size();
            int rentalCount = rentalService.getRentalsByOwner(user.getLinkedId()).size();
            model.addAttribute("propertyCount", propertyCount);
            model.addAttribute("rentalCount", rentalCount);
        } else if ("CUSTOMER".equals(user.getUserType())) {
            // Customer-specific statistics
            int rentalCount = rentalService.getRentalsByCustomer(user.getLinkedId()).size();
            Double totalPayments = paymentService.getTotalPaymentsByCustomer(user.getLinkedId());
            model.addAttribute("rentalCount", rentalCount);
            model.addAttribute("totalPayments", totalPayments);
        }
        
        return "dashboard";
    }
}