package com.rental.controller;

import com.rental.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private OwnerRepository ownerRepo;
    
    @Autowired
    private PropertyRepository propertyRepo;
    
    @Autowired
    private CustomerRepository customerRepo;
    
    @Autowired
    private RentalAgreementRepository rentalRepo;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalOwners", ownerRepo.count());
        model.addAttribute("totalProperties", propertyRepo.count());
        model.addAttribute("totalCustomers", customerRepo.count());
        model.addAttribute("totalRentals", rentalRepo.count());
        return "index";
    }
}