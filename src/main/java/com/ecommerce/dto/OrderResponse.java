package com.ecommerce.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class OrderResponse {

    private Integer orderId;
    private LocalDate orderDate;
    private String customerName;                // e.g. "John Doe"
    private String shippingAddress;             // formatted string
    private String billingAddress;              // formatted string
    private List<OrderItemResponse> items;
}