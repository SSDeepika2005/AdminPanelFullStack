package com.example.AdminPanel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.AdminPanel.model.Customer;
import com.example.AdminPanel.service.CustomerService;

@RestController
public class CustomerController {

	@Autowired 
	CustomerService cservice;
	@GetMapping("/api/getcustomer")
	public List<Customer> getCustomer()
	{
		return cservice.getCustomer();
		  
	}
	
	@GetMapping("/api/{id}/getcustomerId")   
	public ResponseEntity<?> getCustomerById(@PathVariable long id)
	{
		return cservice. getCustomerById(id); 
	}
	
	@PostMapping("/api/addcustomer")
	public ResponseEntity<?> addCustomer(@RequestBody Customer cus)
	{
		return cservice.addCustomers(cus);
		
	}
}
