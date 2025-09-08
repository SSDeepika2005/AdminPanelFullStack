package com.example.AdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.AdminPanel.model.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory,Long>{
   
}
