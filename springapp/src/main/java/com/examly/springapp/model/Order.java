package com.examly.springapp.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@Entity
@Data
@Builder
@NoArgsConstructor
@Table(name="Order")
public class Order {

   
   
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long orderId;

   private String customerName;
   private String customerEmail;
   private String shippingAddress;
//    private String orderItems;
   private double totalAmount;
   private String orderStatus;

   private LocalDateTime orderDate;
   

   @OneToMany(mappedBy ="order", cascade=CascadeType.ALL)
   private List<OrderItem>orderItems;

   
    
}
