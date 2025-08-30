package com.examly.springapp.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class OrderItem {

    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int orderItemId;

    private int productId;
    private int quantity;
    private double priceAtPurchase;
    private double subTotal;
    @ManyToOne
    @JoinColumn(name = "orderId")
    private Order order;
    
}
