package com.examly.springapp.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.model.Order;
import com.examly.springapp.repository.OrderRepository;

@Service
public class OrderService {

    public final OrderRepository repo;
    @Autowired

    public OrderService(OrderRepository r)
    {
        this.repo=r;
    }


//    public Order createOrder(OrderCreateRequest dto)
//    {
//      Order o=new Order();
//     o.setCustomerName(dto.getCustomerName());
//     o.setCustomerEmail(dto.getCustomerEmail());
//     o.setOrderDate(LocalDateTime.now());
//     o.setShippingAddress(dto.getShippingAddress());
//     o.setOrderStatus("Pending");

// repo.save(o);


//    }
}
