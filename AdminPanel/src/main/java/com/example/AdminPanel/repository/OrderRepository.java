package com.example.AdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AdminPanel.model.Order;



public interface OrderRepository extends JpaRepository<Order,Long>{

}
