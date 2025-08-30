package com.examly.springapp.service;



import java.util.List;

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

}
