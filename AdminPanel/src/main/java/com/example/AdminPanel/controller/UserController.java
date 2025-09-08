package com.example.AdminPanel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AdminPanel.model.Product;
import com.example.AdminPanel.model.User;
import com.example.AdminPanel.service.UserService;

@RestController
public class UserController {

	//this is admin
	@Autowired 
	UserService userService;
	@GetMapping("/api/adminactionGet")
	public List<User> actionget()    
	{        
		return userService. getinfofun();  
		   
	}  
	
}
