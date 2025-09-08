package com.example.AdminPanel.model;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;


import com.example.AdminPanel.repository.InventoryRepo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Entity
@Builder
@Data
@Table(name="inventory")
public class Inventory {

	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)                                       
    private Long id;
	@OneToOne
	@JoinColumn(name="id")
	private Product productId;  
	
	private int maxStock;   
	private int currentStock;
	private LocalDate lastRestockedDate;
	
	
}
