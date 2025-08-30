package com.examly.springapp.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;
@Data

 public class OrderCreateRequest {

  private String customerName;
  private String customerEmail;
  private String shippingAddress;
  private List<OrderItemCreateRequest>orderItems;
  
  // private int id;
  // private double totalAmount;
  // private String status;
  // private LocalDateTime orderDate;


}
