package com.sahaaya.backend;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    // Temporary user list (replace with real user DB later)
    private List<User> users = new ArrayList<>();
    
    // Add a sample user for testing
    public ProductController() {
        users.add(new User("Dhruv", "dhruv@example.com"));
    }

    private List<Product> products = new ArrayList<>();

    // Add a new product
    @PostMapping("/add")
    public String addProduct(@RequestBody Product product) {
        // Check if seller email exists
        boolean userExists = users.stream()
                .anyMatch(u -> u.getEmail().equals(product.getSellerEmail()));

        if (!userExists) {
            return "Error: Seller not registered!";
        }

        products.add(product);
        return "Product " + product.getName() + " added successfully by " + product.getSellerEmail();
    }

    // List all products
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return products;
    }

    // List products by seller
    @GetMapping("/seller/{email}")
    public List<Product> getProductsBySeller(@PathVariable String email) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getSellerEmail().equals(email)) {
                result.add(p);
            }
        }
        return result;
    }
}
