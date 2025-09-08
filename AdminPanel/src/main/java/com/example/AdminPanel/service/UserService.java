package com.example.AdminPanel.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import com.example.AdminPanel.model.Product;
import com.example.AdminPanel.model.User;
import com.example.AdminPanel.repository.UserRepo;
  
@Service
public class UserService {

	@Autowired 
	UserRepo userRepo;   
	
	public List<User> getinfofun()
	{      
		return userRepo.findAll();
		
	}
	
	
}
