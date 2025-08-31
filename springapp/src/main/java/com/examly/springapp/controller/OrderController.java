package com.examly.springapp.controller;
/*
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
*/



import com.examly.springapp.dto.OrderCreateRequest;

// import com.examly.springapp.model.Order;
// import com.examly.springapp.service.OrderService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Map;

// @RestController
// @RequestMapping("/api/orders")
// public class OrderController {

//     @Autowired
//     private OrderService orderService;

   
//     @PostMapping
//     public ResponseEntity<Order> createOrder(@RequestBody Map<String, Object> payload) {
//         Order order = orderService.createOrder(payload);
//         return ResponseEntity.status(201).body(order); // 201 Created
//     }

   
//     @GetMapping
//     public List<Order> getAllOrders() {
//         return orderService.getAllOrders();
//     }

   
//     @GetMapping("/{id}")
//     public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
//         Order order = orderService.getOrderById(id);
//         if (order == null) {
//             return ResponseEntity.notFound().build();
//         }
//         return ResponseEntity.ok(order);
//     }

   
//     @PatchMapping("/{id}/status")
//     public ResponseEntity<Map<String, Object>> updateOrderStatus(
//             @PathVariable Long id,
//             @RequestBody Map<String, String> body) {

//         String status = body.get("status");
//         Order updated = orderService.updateStatus(id, status);

//         if (updated == null) {
//             return ResponseEntity.notFound().build();
//         }

//         // Response only contains { "id": ..., "status": ... }
//         return ResponseEntity.ok(Map.of(
//                 "id", updated.getId(),
//                 "status", updated.getStatus()
//         ));
//     }
// }


import com.examly.springapp.model.Order;
import com.examly.springapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
/*
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

   
    @PostMapping
    public Order createOrder(@RequestBody Map<String, Object> payload) {
        return orderService.createOrder(payload);
    }

    
    @PutMapping("/1/status")
    public Order updateOrderStatus( Long id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        return orderService.updateStatus(id, status);
    }
}
*/

// @RestController
// @RequestMapping("/api/orders")
// public class OrderController {

//     private final OrderService orderService;

//     @Autowired
//     public OrderController(OrderService orderService) {
//         this.orderService = orderService;
//     }

//     @PostMapping
//     public ResponseEntity<Order> createOrder(@RequestBody OrderCreateRequest dto) {
//         Order order = orderService.createOrder(dto);
//         return ResponseEntity.status(201).body(order);
//     }

//     @PutMapping("/{id}/status")
//     public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id,
//                                                    @RequestBody Map<String, String> body) {
//         String status = body.get("status");
//         Order updated = orderService.updateStatus(id, status);
//         return ResponseEntity.ok(updated);
//     }
// }




@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderCreateRequest dto) {
        Order order = orderService.createOrder(dto);
        return ResponseEntity.status(201).body(order);
    }

    // @PatchMapping("/{id}/status") 
    // public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id,
    //                                                @RequestBody Map<String, String> body) {
    //     String status = body.get("status");
    //     Order updated = orderService.updateStatus(id, status);
    //     return ResponseEntity.ok(updated);
    // }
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

}
