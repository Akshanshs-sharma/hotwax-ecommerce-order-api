package com.ecommerce.dto;

import lombok.Data;

@Data
public class OrderUpdateRequest {

    private Integer shippingContactMechId;
    private Integer billingContactMechId;
    // You can add more fields if needed (status, etc.)
}