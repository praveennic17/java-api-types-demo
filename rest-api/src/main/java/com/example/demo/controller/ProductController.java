
package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public List<String> getAllProducts() {
        return List.of("Laptop", "Phone", "Tablet");
    }

    @PostMapping
    public String saveProduct(@RequestBody String product) {
        return "Saved: " + product;
    }
}
