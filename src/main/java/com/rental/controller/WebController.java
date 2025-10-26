package com.rental.controller;

import com.rental.model.Customer;
import com.rental.model.Owner;
import com.rental.model.Property;
import com.rental.repository.CustomerRepository;
import com.rental.repository.OwnerRepository;
import com.rental.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WebController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @GetMapping("/loadSampleData")
    @ResponseBody
    public String loadSampleData() {
        try {
            // Create and save sample owners
            Owner o1 = new Owner("O001", "Ramesh Reddy", "9849054321");
            Owner o2 = new Owner("O002", "Praveen Kumar", "9885678901");
            Owner o3 = new Owner("O003", "Sunitha Rao", "9963124578");
            Owner o4 = new Owner("O004", "Ajay Varma", "9701123456");
            
            ownerRepository.save(o1);
            ownerRepository.save(o2);
            ownerRepository.save(o3);
            ownerRepository.save(o4);

            // Create and save sample customers
            Customer c1 = new Customer();
            c1.setCustomerId("C001");
            c1.setCustomerName("Rajesh Naidu");
            c1.setContactNumber("9876543210");
            c1.setOccupation("IT Employee at Infosys");
            customerRepository.save(c1);

            Customer c2 = new Customer();
            c2.setCustomerId("C002");
            c2.setCustomerName("Karthik Reddy");
            c2.setContactNumber("9876543211");
            c2.setOccupation("Doctor at Apollo Hospital");
            customerRepository.save(c2);

            Customer c3 = new Customer();
            c3.setCustomerId("C003");
            c3.setCustomerName("Suresh Goud");
            c3.setContactNumber("9876543212");
            c3.setOccupation("MBA Student");
            customerRepository.save(c3);

            Customer c4 = new Customer();
            c4.setCustomerId("C004");
            c4.setCustomerName("Arjun Varma");
            c4.setContactNumber("9876543213");
            c4.setOccupation("Small business owner");
            customerRepository.save(c4);

            Customer c5 = new Customer();
            c5.setCustomerId("C005");
            c5.setCustomerName("Nikhil Sharma");
            c5.setContactNumber("9876543214");
            c5.setOccupation("Software developer");
            customerRepository.save(c5);

            Customer c6 = new Customer();
            c6.setCustomerId("C006");
            c6.setCustomerName("Manoj Teja");
            c6.setContactNumber("9050345678");
            c6.setOccupation("Lecturer");
            customerRepository.save(c6);

            // Create and save sample properties
            Property p1 = new Property();
            p1.setPropertyId("P001");
            p1.setOwnerId("O001");
            p1.setPrice(15000.0);
            p1.setAddress("Flat No. 203, SMR Vinay City");
            p1.setCity("Hyderabad");
            p1.setLocality("Bachupally");
            p1.setPropertyType("Residential");
            p1.setSqFeet(1100);
            p1.setBedrooms(2);
            p1.setBathrooms(2);
            p1.setDescription("2BHK Apartment, 2 Bathrooms, 5 years old");
            p1.setStatus("Available");
            propertyRepository.save(p1);

            Property p2 = new Property();
            p2.setPropertyId("P002");
            p2.setOwnerId("O001");
            p2.setPrice(18000.0);
            p2.setAddress("Villa No. 12, Green County");
            p2.setCity("Hyderabad");
            p2.setLocality("Nizampet");
            p2.setPropertyType("Residential");
            p2.setSqFeet(1600);
            p2.setBedrooms(3);
            p2.setBathrooms(3);
            p2.setDescription("3BHK Independent House, 3 Bathrooms, 4 years old");
            p2.setStatus("Available");
            propertyRepository.save(p2);

            Property p3 = new Property();
            p3.setPropertyId("P003");
            p3.setOwnerId("O002");
            p3.setPrice(14000.0);
            p3.setAddress("Flat No. 402, Sri Sai Heights");
            p3.setCity("Hyderabad");
            p3.setLocality("Pragathi Nagar");
            p3.setPropertyType("Residential");
            p3.setSqFeet(1000);
            p3.setBedrooms(2);
            p3.setBathrooms(2);
            p3.setDescription("2BHK Apartment, 2 Bathrooms, 3 years old");
            p3.setStatus("Available");
            propertyRepository.save(p3);

            Property p4 = new Property();
            p4.setPropertyId("P004");
            p4.setOwnerId("O003");
            p4.setPrice(20000.0);
            p4.setAddress("Shop No. 5, MRC Complex, Road No. 2");
            p4.setCity("Hyderabad");
            p4.setLocality("KPHB Colony");
            p4.setPropertyType("Commercial");
            p4.setSqFeet(800);
            p4.setDescription("Small commercial shop, ground floor, 6 years old");
            p4.setStatus("Available");
            propertyRepository.save(p4);

            Property p5 = new Property();
            p5.setPropertyId("P005");
            p5.setOwnerId("O004");
            p5.setPrice(16000.0);
            p5.setAddress("Flat No. 309, Rainbow Apartments");
            p5.setCity("Hyderabad");
            p5.setLocality("Madinaguda");
            p5.setPropertyType("Residential");
            p5.setSqFeet(1200);
            p5.setBedrooms(2);
            p5.setBathrooms(2);
            p5.setDescription("2BHK Flat, 2 Bathrooms, 2 years old");
            p5.setStatus("Available");
            propertyRepository.save(p5);

            Property p6 = new Property();
            p6.setPropertyId("P006");
            p6.setOwnerId("O004");
            p6.setPrice(22000.0);
            p6.setAddress("Plot No. 45, Lakeview Residency");
            p6.setCity("Hyderabad");
            p6.setLocality("Miyapur");
            p6.setPropertyType("Residential");
            p6.setSqFeet(1800);
            p6.setBedrooms(3);
            p6.setBathrooms(3);
            p6.setDescription("3BHK Apartment, modern interiors, 1 year old");
            p6.setStatus("Available");
            propertyRepository.save(p6);

            return buildSuccessHtml();

        } catch (Exception e) {
            return buildErrorHtml(e.getMessage());
        }
    }

    private String buildSuccessHtml() {
        return "<html><head><style>" +
                "body{font-family:Arial;background:linear-gradient(135deg,#667eea,#764ba2);margin:0;padding:50px;}" +
                ".success{background:white;padding:40px;border-radius:10px;box-shadow:0 10px 40px rgba(0,0,0,0.2);max-width:600px;margin:0 auto;}" +
                "h1{color:#10b981;margin:0 0 20px 0;}p{color:#666;font-size:18px;}.stats{margin-top:30px;}" +
                ".stats p{background:#f3f4f6;padding:15px;border-radius:5px;margin:10px 0;}" +
                ".btn{display:inline-block;background:#667eea;color:white;padding:12px 30px;text-decoration:none;border-radius:5px;margin-top:20px;margin-right:10px;}" +
                ".btn:hover{background:#5568d3;}" +
                "</style></head><body>" +
                "<div class='success'><h1>✅ Success!</h1><p>Sample data loaded successfully</p>" +
                "<div class='stats'>" +
                "<p><strong>4 Owners</strong> added</p>" +
                "<p><strong>6 Customers</strong> added</p>" +
                "<p><strong>6 Properties</strong> added</p>" +
                "</div>" +
                "<a href='/login' class='btn'>Go to Login</a> " +
                "<a href='/' class='btn'>Go to Home</a>" +
                "</div></body></html>";
    }

    private String buildErrorHtml(String errorMessage) {
        return "<html><head><style>" +
                "body{font-family:Arial;background:#fee;padding:50px;}" +
                ".error{background:white;padding:40px;border-radius:10px;max-width:600px;margin:0 auto;border-left:5px solid #ef4444;}" +
                "h1{color:#ef4444;}" +
                ".btn{display:inline-block;background:#3b82f6;color:white;padding:12px 30px;text-decoration:none;border-radius:5px;margin-top:20px;}" +
                "</style></head><body>" +
                "<div class='error'><h1>❌ Error</h1><p>" + errorMessage + "</p>" +
                "<a href='/' class='btn'>Go Back</a>" +
                "</div></body></html>";
    }
}