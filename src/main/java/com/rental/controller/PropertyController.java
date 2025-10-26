package com.rental.controller;

import com.rental.model.Property;
import com.rental.model.User;
import com.rental.service.PropertyService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/properties")
public class PropertyController {
    
    @Autowired
    private PropertyService propertyService;
    
    @GetMapping
    public String listProperties(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        List<Property> properties;
        if ("OWNER".equals(user.getUserType())) {
            properties = propertyService.getPropertiesByOwner(user.getLinkedId());
        } else {
            properties = propertyService.getAvailableProperties();
        }
        
        model.addAttribute("properties", properties);
        model.addAttribute("userType", user.getUserType());
        return "properties";
    }
    
    @GetMapping("/add")
    public String addPropertyForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"OWNER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        model.addAttribute("property", new Property());
        return "add-property";
    }
    
    @PostMapping("/add")
    public String addProperty(@ModelAttribute Property property,
                            HttpSession session,
                            Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"OWNER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        try {
            property.setOwnerId(user.getLinkedId());
            property.setStatus("Available");
            propertyService.saveProperty(property);
            return "redirect:/properties?success=Property added successfully";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add property: " + e.getMessage());
            model.addAttribute("property", property);
            return "add-property";
        }
    }
    
    @GetMapping("/{id}")
    public String viewProperty(@PathVariable String id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Property property = propertyService.getPropertyById(id);
        if (property == null) {
            return "redirect:/properties?error=Property not found";
        }
        
        model.addAttribute("property", property);
        model.addAttribute("userType", user.getUserType());
        return "property-detail";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteProperty(@PathVariable String id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"OWNER".equals(user.getUserType())) {
            return "redirect:/login";
        }
        
        try {
            propertyService.deleteProperty(id);
            return "redirect:/properties?success=Property deleted successfully";
        } catch (Exception e) {
            return "redirect:/properties?error=Failed to delete property";
        }
    }
}