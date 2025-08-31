// package com.examly.springapp.dto;

// import lombok.Data;

// @Data
// public class OrderItemCreateRequest {

//     private long productId;
//     private int quantity;
   

// }
package com.examly.springapp.dto;

import lombok.Data;

@Data
public class OrderItemCreateRequest {
    private Long productId;
    private int quantity;
}
