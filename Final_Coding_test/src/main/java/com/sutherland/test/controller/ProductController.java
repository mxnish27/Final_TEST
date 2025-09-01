package com.sutherland.test.controller;

import com.sutherland.test.entity.Product;
import com.sutherland.test.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/getAllProducts")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/getByTypeAndPrice")
    public List<Product> getByTypeAndPrice(
            @RequestParam String type,
            @RequestParam double price) {
        return productService.getByTypeAndPrice(type, price);
    }
}

