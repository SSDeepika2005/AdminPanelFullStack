package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.model.Order;
import com.examly.springapp.service.OrderService;

@RestController
public class OrderController {



    OrderService orderservice;
    @Autowired
    public OrderController(OrderService os)
    {
        this.orderservice=os;
    }

    @PostMapping("/api/orders")
public ResponseEntity<Order>createOrder(@RequestBody OrderCreateRequest dto)
{
    Order order = null;
    try {
        order = orderservice.createOrder(dto);


        
    } catch (Exception e) {
      
        e.printStackTrace();
    }
    
    return ResponseEntity.status(201).body(order); 
}

   
}
