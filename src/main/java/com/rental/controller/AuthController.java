package com.rental.controller;

import com.rental.model.User;
import com.rental.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        // Redirect to dashboard if already logged in
        if (session.getAttribute("user") != null) {
            return "redirect:/dashboard";
        }
        return "login";
    }
    
    @GetMapping("/register")
    public String registerPage(HttpSession session) {
        // Redirect to dashboard if already logged in
        if (session.getAttribute("user") != null) {
            return "redirect:/dashboard";
        }
        return "register";
    }
    
    @PostMapping("/login")
    public String login(@RequestParam String username,
                       @RequestParam String password,
                       HttpSession session,
                       Model model) {
        try {
            Optional<User> userOpt = authService.login(username, password);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                session.setAttribute("user", user);
                session.setAttribute("userId", user.getId());
                session.setAttribute("userType", user.getUserType());
                session.setAttribute("userName", user.getFullName());
                session.setAttribute("linkedId", user.getLinkedId());
                return "redirect:/dashboard";
            } else {
                model.addAttribute("error", "Invalid username or password!");
                return "login";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Login failed: " + e.getMessage());
            return "login";
        }
    }
    
    @PostMapping("/register/owner")
    public String registerOwner(@ModelAttribute User user,
                               @RequestParam String contactNumber,
                               Model model) {
        try {
            authService.registerOwner(user, contactNumber);
            model.addAttribute("success", "Registration successful! Please login.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
    
    @PostMapping("/register/customer")
    public String registerCustomer(@ModelAttribute User user,
                                  @RequestParam String occupation,
                                  Model model) {
        try {
            authService.registerCustomer(user, occupation);
            model.addAttribute("success", "Registration successful! Please login.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}