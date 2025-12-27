package com.ecommerce.dto;

import lombok.Data;

@Data
public class OrderItemUpdateRequest {

    private Integer quantity;
    private String status;
}