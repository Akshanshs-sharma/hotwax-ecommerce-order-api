package com.ecommerce.dto;

import lombok.Data;

@Data
public class OrderItemResponse {

    private Integer seqId;          // order_item_seq_id
    private String productName;     // from Product table
    private Integer quantity;
    private String status;
}