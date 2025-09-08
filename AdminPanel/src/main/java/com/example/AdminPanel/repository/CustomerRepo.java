package com.example.AdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AdminPanel.model.Customer;  

public interface CustomerRepo extends JpaRepository<Customer,Long>{

	 
}
