package com.examly.springapp.controller;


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
}
