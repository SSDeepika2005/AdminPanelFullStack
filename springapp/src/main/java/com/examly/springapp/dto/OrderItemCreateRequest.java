package com.examly.springapp.dto;

import lombok.Data;

@Data
public class OrderItemCreateRequest {

    private long productId;
    private int quantity;
    // private double priceAtPurchase;

}
