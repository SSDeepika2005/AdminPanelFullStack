package com.examly.springapp.controller;

/*
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController

public class ProductController {

     
    public final ProductService service;
    
    @Autowired
    public ProductController(ProductService s)
    {
        this.service=s;
    }
    @PostMapping("/api/products")
    public Product createProduct(@RequestBody Product product)
    {
        return service.createProduct(product);
    }
}*/



import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        try {
            Product saved = productService.createProduct(product);
            return ResponseEntity.status(201).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                java.util.Map.of("message", "Invalid product data")
            );
        }
    }

    // @GetMapping
    // public List<Product> getallproduct()
    // {
    //     return productService.allproducts();
    // }
    


    @GetMapping
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {
        List<Product> products = productService.filterProducts(category, minPrice, maxPrice);
        return ResponseEntity.ok(products);
    }
}
