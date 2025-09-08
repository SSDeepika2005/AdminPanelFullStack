package com.example.AdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.AdminPanel.model.Payment;

@Repository
public interface PaymentRepo extends JpaRepository<Payment,Long>{
	

}
