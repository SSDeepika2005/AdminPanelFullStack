package com.examly.springapp.model;
/* 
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
    
}*/

/*
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;

    private Double priceAtPurchase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Product product;
}
*/


// import jakarta.persistence.*;
// import lombok.*;

// @Entity
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// @Table(name = "order_items")
// public class OrderItem {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private Integer quantity;

//     private Double priceAtPurchase; // <-- make sure this matches tests

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "order_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private Order order;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "product_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private Product product;
// }


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore   // prevent infinite recursion when serializing Order → OrderItem → Order → ...
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    private double priceAtPurchase;
}
