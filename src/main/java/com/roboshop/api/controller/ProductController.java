package com.roboshop.api.controller;

import com.roboshop.api.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ProductController {

    private final List<Product> products = List.of(
        new Product(1L, "RoboGuard X1",
            "Advanced security robot with 360° surveillance, motion detection, and real-time alerts.",
            1299.99, "Security", "https://placehold.co/400x300/1a1a2e/00d4ff?text=RoboGuard+X1", 4.7, true),

        new Product(2L, "ArmBot Pro 5000",
            "Industrial-grade robotic arm with 6-axis precision movement, ideal for manufacturing.",
            2499.00, "Industrial", "https://placehold.co/400x300/1a1a2e/00d4ff?text=ArmBot+Pro", 4.9, true),

        new Product(3L, "EduBot Spark",
            "Interactive learning robot for kids aged 8+. Teaches coding, math, and science through play.",
            399.00, "Education", "https://placehold.co/400x300/1a1a2e/00d4ff?text=EduBot+Spark", 4.5, true),

        new Product(4L, "DroneX Falcon",
            "Autonomous aerial robot with 4K camera, obstacle avoidance, and 45-min flight time.",
            799.00, "Aerial", "https://placehold.co/400x300/1a1a2e/00d4ff?text=DroneX+Falcon", 4.6, true),

        new Product(5L, "CleanBot Home",
            "Smart home cleaning robot with AI mapping, auto-emptying dock, and voice assistant support.",
            599.00, "Home", "https://placehold.co/400x300/1a1a2e/00d4ff?text=CleanBot+Home", 4.4, true),

        new Product(6L, "SurgBot Assist",
            "Precision medical assistance robot for surgical support with haptic feedback and tremor cancellation.",
            4999.00, "Medical", "https://placehold.co/400x300/1a1a2e/00d4ff?text=SurgBot+Assist", 5.0, false),

        new Product(7L, "RoboChef 3000",
            "AI-powered kitchen robot that can prepare over 500 recipes with multi-arm coordination.",
            899.00, "Home", "https://placehold.co/400x300/1a1a2e/00d4ff?text=RoboChef+3000", 4.3, true),

        new Product(8L, "ExploreBot Terra",
            "Rugged terrain exploration robot with GPS, sonar, and environmental sensors.",
            1799.00, "Exploration", "https://placehold.co/400x300/1a1a2e/00d4ff?text=ExploreBot", 4.8, true)
    );

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return products.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return products.stream()
            .filter(p -> p.getCategory().equalsIgnoreCase(category))
            .toList();
    }
}
