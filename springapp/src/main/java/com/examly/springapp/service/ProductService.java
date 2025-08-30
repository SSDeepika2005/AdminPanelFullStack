package com.examly.springapp.service;


/*import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepository;

@Service

public class ProductService {

  
public final ProductRepository repo;
@Autowired
public ProductService(ProductRepository repo)
{
    this.repo=repo;
}


public Product createProduct(Product product)
{
    return repo.save(product);
}

}*/



import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product createProduct(Product product) {
        if (product.getName() == null || product.getName().isBlank()
                || product.getPrice() == null || product.getPrice() < 0
                || product.getCategory() == null || product.getCategory().isBlank()) {
            throw new IllegalArgumentException("Invalid product data");
        }
        return productRepository.save(product);
    }

    public List<Product> filterProducts(String category, Double minPrice, Double maxPrice) {
        List<Product> all = productRepository.findAll();
        return all.stream()
                .filter(p -> category == null || p.getCategory().equalsIgnoreCase(category))
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    //getting all 
    public List<Product> allproducts()
    {
        return productRepository.findAll();
    }
}


