package com.examly.springapp.service;
/*
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.dto.OrderItemCreateRequest;
import com.examly.springapp.exception.CustomExceptionHandler;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderItem;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.OrderRepository;
import com.examly.springapp.repository.ProductRepository;

@Service
public class OrderService {

    public final OrderRepository repo;
    public final ProductRepository ProductRepos;
    @Autowired

    public OrderService(OrderRepository r, ProductRepository pr)
    {
        this.repo=r;
        this.ProductRepos=pr;
    }


   public Order createOrder(OrderCreateRequest dto)
   {
     Order o=new Order();
    o.setCustomerName(dto.getCustomerName());
    o.setCustomerEmail(dto.getCustomerEmail());
    o.setOrderDate(LocalDateTime.now());
    o.setShippingAddress(dto.getShippingAddress());
    o.setStatus("PENDING");


    List<OrderItem> items=new ArrayList<>();
    double totalAmount=0;
    for(OrderItemCreateRequest itemdto:dto.getOrderItems())
    {
        Product product=ProductRepos.findById(itemdto.getProductId()).orElseThrow(()->new RuntimeException("Product not found"));

        if(product.getStockQuantity()<itemdto.getQuantity())
        {
            throw new CustomExceptionHandler("Insufficient");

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
*/



import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.dto.OrderItemCreateRequest;

import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderItem;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.OrderRepository;
import com.examly.springapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
/*
@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Map<String, Object> payload) {
        String customerName = (String) payload.get("customerName");
        String customerEmail = (String) payload.get("customerEmail");
        String shippingAddress = (String) payload.get("shippingAddress");

        List<Map<String, Object>> items = (List<Map<String, Object>>) payload.get("orderItems");
        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0.0;

        for (Map<String, Object> item : items) {
            Long productId = Long.valueOf(item.get("productId").toString());
            int quantity = (int) item.get("quantity");

            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new IllegalArgumentException("Product not found"));

            if (product.getStockQuantity() < quantity) {
                throw new IllegalArgumentException("Insufficient stock");
            }

            product.setStockQuantity(product.getStockQuantity() - quantity);
            productRepository.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPriceAtPurchase(product.getPrice() * quantity);
             
            orderItems.add(orderItem);

            total += product.getPrice() * quantity;
        }

        Order order = new Order();
        order.setCustomerName(customerName);
        order.setCustomerEmail(customerEmail);
        order.setShippingAddress(shippingAddress);
        order.setOrderItems(orderItems);
        order.setTotalAmount(total);
        order.setStatus("CREATED");

        return orderRepository.save(order);
    }

public Order updateStatus(Long id, String status) {
Order order = orderRepository.findById(id)
.orElseThrow(() -> new RuntimeException("Order not found"));

if (!List.of("CREATED", "SHIPPED", "DELIVERED", "CANCELLED").contains(status)) {
throw new IllegalArgumentException("Invalid status");
}

order.setStatus(status);
return orderRepository.save(order);
}
} 
// */
// @Service
// public class OrderService {

//     private final ProductRepository productRepository;
//     private final OrderRepository orderRepository;

//     @Autowired
//     public OrderService(ProductRepository productRepository, OrderRepository orderRepository) {
//         this.productRepository = productRepository;
//         this.orderRepository = orderRepository;
//     }

//     public Order createOrder(OrderCreateRequest dto) {
//         List<OrderItem> orderItems = new ArrayList<>();
//         double total = 0.0;
//         Order order = new Order();
//         for (OrderItemCreateRequest itemDto : dto.getOrderItems()) {
//             Product product = productRepository.findById(itemDto.getProductId())
//                     .orElseThrow(() -> new CustomExceptionHandler(itemDto.getProductId()));

//             if (product.getStockQuantity() < itemDto.getQuantity()) {
//                 throw new IllegalArgumentException("Insufficient stock");
//             }

//             product.setStockQuantity(product.getStockQuantity() - itemDto.getQuantity());
//             productRepository.save(product);

//             OrderItem orderItem = new OrderItem();
//             orderItem.setProduct(product);
//             orderItem.setQuantity(itemDto.getQuantity());
//             orderItem.setPriceAtPurchase(product.getPrice()); 
//             orderItem.setOrder(order);
//             orderItems.add(orderItem);

//             total += product.getPrice() * itemDto.getQuantity();
//         }

       
//         order.setCustomerName(dto.getCustomerName());
//         order.setCustomerEmail(dto.getCustomerEmail());
//         order.setShippingAddress(dto.getShippingAddress());
//         order.setOrderItems(orderItems);
//         order.setTotalAmount(total);
//         order.setStatus("PENDING");
//         order.setOrderDate(java.time.LocalDateTime.now());

//         return orderRepository.save(order);
//     }

//     public Order updateStatus(Long id, String status) {
//         Order order = orderRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Order not found"));

//         if (!List.of("PENDING", "CREATED", "SHIPPED", "DELIVERED", "CANCELLED").contains(status)) {
//             throw new IllegalArgumentException("Invalid status");
//         }

//         order.setStatus(status);
//         return orderRepository.save(order);
//     }
// }





@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderCreateRequest dto) {
        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0.0;
        Order order = new Order();

        for (OrderItemCreateRequest itemDto : dto.getOrderItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStockQuantity() < itemDto.getQuantity()) {
                throw new IllegalArgumentException("Insufficient stock");
            }

           product.setStockQuantity(product.getStockQuantity() - itemDto.getQuantity());
productRepository.save(product);

OrderItem orderItem = new OrderItem();
orderItem.setProduct(product);
orderItem.setQuantity(itemDto.getQuantity());
orderItem.setPriceAtPurchase(product.getPrice());
orderItem.setOrder(order);

orderItems.add(orderItem);
total += product.getPrice() * itemDto.getQuantity();
}

order.setCustomerName(dto.getCustomerName());
order.setCustomerEmail(dto.getCustomerEmail());
order.setShippingAddress(dto.getShippingAddress());
order.setOrderItems(orderItems);
order.setTotalAmount(total);
order.setStatus("PENDING");
order.setOrderDate(java.time.LocalDateTime.now());

return orderRepository.save(order);
}

public Order updateStatus(Long id, String status) {
Order order = orderRepository.findById(id)
.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

if (!List.of("PENDING", "CREATED", "SHIPPED", "DELIVERED", "CANCELLED").contains(status)) {
throw new IllegalArgumentException("Invalid status");
}

order.setStatus(status);
return orderRepository.save(order);
}
}
