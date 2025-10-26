package com.rental.service;

import com.rental.model.*;
import com.rental.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private OwnerRepository ownerRepo;
    
    @Autowired
    private CustomerRepository customerRepo;

    @Transactional
    public User registerOwner(User user, String contactNumber) {
        // Validate username and email
        if (userRepo.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }
        if (userRepo.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        // Create Owner record
        Owner owner = new Owner();
        long count = ownerRepo.count();
        String ownerId = "O" + String.format("%03d", count + 1);
        owner.setOwnerId(ownerId);
        owner.setOwnerName(user.getFullName());
        owner.setContactNumber(contactNumber);
        owner.setEmail(user.getEmail());
        ownerRepo.save(owner);

        // Create User record
        user.setUserType("OWNER");
        user.setLinkedId(ownerId);
        user.setActive(true);
        return userRepo.save(user);
    }

    @Transactional
    public User registerCustomer(User user, String occupation) {
        // Validate username and email
        if (userRepo.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }
        if (userRepo.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        // Create Customer record
        Customer customer = new Customer();
        long count = customerRepo.count();
        String customerId = "C" + String.format("%03d", count + 1);
        customer.setCustomerId(customerId);
        customer.setCustomerName(user.getFullName());
        customer.setContactNumber(user.getPhoneNumber());
        customer.setEmail(user.getEmail());
        customer.setOccupation(occupation);
        customerRepo.save(customer);

        // Create User record
        user.setUserType("CUSTOMER");
        user.setLinkedId(customerId);
        user.setActive(true);
        return userRepo.save(user);
    }

    public Optional<User> login(String username, String password) {
        Optional<User> userOpt = userRepo.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // In production, use BCrypt password encoding
            if (user.getPassword().equals(password) && user.getActive()) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
    
    public User getUserByLinkedId(String linkedId) {
        return userRepo.findByLinkedId(linkedId).orElse(null);
    }
}