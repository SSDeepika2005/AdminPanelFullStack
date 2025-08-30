package com.examly.springapp.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.dto.OrderItemCreateRequest;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderItem;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.OrderRepository;
import com.examly.springapp.repository.ProductRepository;

@Service
public class OrderService {

    public final OrderRepository repo;
    public final ProductRepository pro_repo;
    @Autowired

    public OrderService(OrderRepository r, ProductRepository pr)
    {
        this.repo=r;
        this.pro_repo=pr;
    }


   public Order createOrder(OrderCreateRequest dto)
   {
     Order o=new Order();
    o.setCustomerName(dto.getCustomerName());
    o.setCustomerEmail(dto.getCustomerEmail());
    o.setOrderDate(LocalDateTime.now());
    o.setShippingAddress(dto.getShippingAddress());
    o.setOrderStatus("Pending");


    List<OrderItem> items=new ArrayList<>();
    double totalAmount=0;
    for(OrderItemCreateRequest itemdto:dto.getOrderItems())
    {
        Product product=pro_repo.findById((long)itemdto.getProductId()).orElseThrow(()->new RuntimeException("Product not found"));

        if(product.getStockQuantity()<itemdto.getQuantity())
        {
            throw new RuntimeException("Insufficient");

        }
        product.setStockQuantity(product.getStockQuantity()-itemdto.getQuantity());

        OrderItem orderitem=new OrderItem();
        orderitem.setProduct(product);
        orderitem.setQuantity(itemdto.getQuantity());
        orderitem.setPriceAtPurchase(product.getPrice());
        orderitem.setOrder(o);

        items.add(orderitem);
        totalAmount+=product.getPrice()*itemdto.getQuantity();


    }   
    
    o.setOrderItems(items);
    o.setTotalAmount(totalAmount);
   return repo.save(o);


   }
}
