package com.example.AdminPanel.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AdminPanel.model.User;

public interface UserRepo extends JpaRepository<User,Long>{
	
	Optional<User>findByUsername(String username);
	

  
}
