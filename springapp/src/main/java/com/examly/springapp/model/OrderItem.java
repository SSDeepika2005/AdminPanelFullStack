package com.examly.springapp.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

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
@Table(name="order_items")
public class OrderItem {

    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;

    private long productId;
    private int quantity;
    private double priceAtPurchase;
    
    @JsonIgnore
    private double subTotal;

    @ManyToOne
    private Product product;
    @ManyToOne
    private Order order;
    
}
