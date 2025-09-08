 package com.examly.springapp.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderCreateRequest {
    private String customerName;
    private String customerEmail;
    private String shippingAddress;
    private List<OrderItemCreateRequest> orderItems;
}
