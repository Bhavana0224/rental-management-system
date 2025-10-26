package com.rental;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RentalManagementApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RentalManagementApplication.class, args);
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🏠 RENTAL MANAGEMENT SYSTEM - STARTED SUCCESSFULLY! 🏠");
        System.out.println("=".repeat(60));
        System.out.println("📍 Server running at: http://localhost:8080");
        System.out.println("🔐 Login page: http://localhost:8080/login");
        System.out.println("📝 Register page: http://localhost:8080/register");
        System.out.println("=".repeat(60) + "\n");
    }
}