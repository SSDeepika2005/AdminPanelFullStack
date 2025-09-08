package com.example.AdminPanel.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AdminPanel.model.Product;



public interface ProductRepository extends JpaRepository<com.example.AdminPanel.model.Product,Long>{

	 List<Product> findByCategory(String category);

	boolean findByName(String name);
}
