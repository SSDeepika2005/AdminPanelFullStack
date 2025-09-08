package com.example.AdminPanel.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.AdminPanel.model.Order;
import com.example.AdminPanel.service.OrderService;




@RestController
//@RequestMapping("/api/orders")
public class OrderController {

	

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

   
    @PostMapping("/api/createorder")
    public ResponseEntity<com.example.AdminPanel.model.Order> createOrder(@RequestBody com.example.AdminPanel.dto.OrderCreateRequest dto) {
        com.example.AdminPanel.model.Order order = orderService.createOrder(dto); 
        return ResponseEntity.status(201).body(order);
    }

    @PatchMapping("/{id}/status")
public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id,
                                               @RequestBody Map<String, String> body) {
    String status = body.get("status");
    Order updated = orderService.updateStatus(id, status);
     
    if (updated == null) { 
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
    }
    
    return ResponseEntity.ok(updated);
    
    }
    @GetMapping("/{num}/{size}/getAll")   
    public org.springframework.data.domain.Page<Order> getAllProducts(@PathVariable int num, @PathVariable int size) 
    {
    	return orderService.fetchAllOrders(num,size);  
    }   
    
    @GetMapping("/{id}/getOrdersbyId")
    public Optional<Order> getOrderwithId(@PathVariable long id)
    {
    	return orderService.fetchById(id);
    	
    }
     

}
