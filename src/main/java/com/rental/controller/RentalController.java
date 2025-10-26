package com.rental.controller;

import com.rental.model.RentalAgreement;
import com.rental.model.Property;
import com.rental.model.User;
import com.rental.service.RentalService;
import com.rental.service.PropertyService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/rentals")
public class RentalController {
    
    @Autowired
    private RentalService rentalService;
    
    @Autowired
    private PropertyService propertyService;
    
    @GetMapping
    public String listRentals(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        List<RentalAgreement> rentals;
        if ("OWNER".equals(user.getUserType())) {
            rentals = rentalService.getRentalsByOwner(user.getLinkedId());
        } else {
            rentals = rentalService.getRentalsByCustomer(user.getLinkedId());
        }
        
        model.addAttribute("rentals", rentals);
        model.addAttribute("userType", user.getUserType());
        return "rentals";
    }
    
    @GetMapping("/create/{propertyId}")
    public String createRentalForm(@PathVariable String propertyId, 
                                  HttpSession session, 
                                  Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"CUSTOMER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        Property property = propertyService.getPropertyById(propertyId);
        if (property == null || !"Available".equals(property.getStatus())) {
            return "redirect:/properties?error=Property not available";
        }
        
        RentalAgreement rental = new RentalAgreement();
        rental.setPropertyId(propertyId);
        rental.setCustomerId(user.getLinkedId());
        rental.setOwnerId(property.getOwnerId());
        rental.setMonthlyRent(property.getPrice());
        
        model.addAttribute("rental", rental);
        model.addAttribute("property", property);
        return "create-rental";
    }
    
    @PostMapping("/create")
    public String createRental(@ModelAttribute RentalAgreement rental,
                              HttpSession session,
                              Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"CUSTOMER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        try {
            rental.setCustomerId(user.getLinkedId());
            rental.setStatus("Active");
            rentalService.createRental(rental);
            return "redirect:/rentals?success=Rental agreement created successfully";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to create rental: " + e.getMessage());
            return "create-rental";
        }
    }
    
    @GetMapping("/terminate/{id}")
    public String terminateRental(@PathVariable String id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        try {
            rentalService.updateRentalStatus(id, "Terminated");
            return "redirect:/rentals?success=Rental terminated successfully";
        } catch (Exception e) {
            return "redirect:/rentals?error=Failed to terminate rental";
        }
    }
}