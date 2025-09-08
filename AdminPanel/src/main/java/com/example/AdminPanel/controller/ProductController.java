package com.example.AdminPanel.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.AdminPanel.model.Product;
import com.example.AdminPanel.service.ProductService;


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

	   
	    


	    @GetMapping
	    public ResponseEntity<List<Product>> filterProducts(
	            @RequestParam(required = false) String category,
	            @RequestParam(required = false) Double minPrice,
	            @RequestParam(required = false) Double maxPrice) {
	        List<Product> products = productService.filterProducts(category, minPrice, maxPrice);
	        return ResponseEntity.ok(products);
	    }
	    
	    
	       
	    @DeleteMapping
	    public ResponseEntity<?> deleteProduct(long id)
	    {
	    	if( productService.deleteProduct(id))
	    	{
	    		return ResponseEntity.status(200).body("Product deleted successfully!!!");
	    	}
	    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
	    }
	    
	    @PutMapping("/{id}/update")
	    public ResponseEntity<?> updateProduct(@PathVariable long id, @RequestBody Product p)
	    {
	    	if( productService.updateProductfun(id,p))
	    	{
	    		return ResponseEntity.status(200).body("Product Updated successfully!!!");
	    	}
	    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Invalid product update");
	    }
	    
	    @GetMapping("/{id}/getByid")
	    public Optional<Product> getByid(@PathVariable long id)
	    {
	    	return productService.getProductByid(id);     
	    }
	    
}
