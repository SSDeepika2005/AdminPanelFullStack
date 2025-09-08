package com.example.AdminPanel.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
@Table(name="users")
public class User {

	@Id 
	private Long id;
	
	private String name;
	private String role;
	private String email;
	private String firstName;
	private String lastName;    
	private boolean isActive;
	private  LocalDateTime createDate;
	private LocalDateTime lastLogin;
	
	
	
	 
	
	
}
