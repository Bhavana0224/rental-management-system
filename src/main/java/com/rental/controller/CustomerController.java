package com.rental.controller;

import com.rental.model.Customer;
import com.rental.model.User;
import com.rental.repository.CustomerRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    
    @Autowired
    private CustomerRepository customerRepo;
    
    @GetMapping
    public String listCustomers(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"OWNER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        List<Customer> customers = customerRepo.findAll();
        model.addAttribute("customers", customers);
        return "customers";
    }
}