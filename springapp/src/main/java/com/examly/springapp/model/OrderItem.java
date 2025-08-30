package com.examly.springapp.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Builder 
@Table(name="OrderItems")
public class OrderItem {

    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int orderItemId;

    private long productId;
    private int quantity;
    private double priceAtPurchase;
    private double subTotal;

    @ManyToOne
    private Product product;
    @ManyToOne
    // @JoinColumn(name = "orderId")
    private Order order;
    
}
