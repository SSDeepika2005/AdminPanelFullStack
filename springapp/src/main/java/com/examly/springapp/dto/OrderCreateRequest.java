package com.examly.springapp.dto;

import java.util.List;

public class OrderCreateRequest {

  private String customerName;
  private String customerEmail;
  private String shippingAddress;
  private List<OrderItemCreateRequest>orderItems;
  
  

}
