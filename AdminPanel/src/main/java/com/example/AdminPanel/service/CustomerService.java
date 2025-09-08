package com.example.AdminPanel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.AdminPanel.model.Customer;
import com.example.AdminPanel.repository.CustomerRepo;

@Service
public class CustomerService {

	CustomerRepo crepo;
	public ResponseEntity<?> getCustomerById(long id)
	{
		Optional<Customer>ans=crepo.findById(id);
		if(ans.isPresent())  
		{
			return ResponseEntity.status(200).body(ans); 
		} 
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ans);
		
	}
	
	public List<Customer> getCustomer()
	{
	     return crepo.findAll();	
	}

	public ResponseEntity addCustomers(Customer cus) {
		// TODO Auto-generated method stub
		boolean flag=true;
		if(cus.getFirstName()==null||cus.getFirstName().trim().isEmpty())
		{
			flag=false;
		}
		
		if(cus.getLastName()==null||cus.getLastName().trim().isEmpty())
		{
			flag=false;
		}
		
		 crepo.save(cus); 
		if(flag)
		{
			return ResponseEntity.status(200).body("Customer Added");
		}
		return ResponseEntity.status(400).body("Customer Added");
		
	}
	
}  
