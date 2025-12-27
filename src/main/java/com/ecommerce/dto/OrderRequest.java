package com.ecommerce.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class OrderRequest {

    @NotNull(message = "Order date is required")
    private LocalDate orderDate;

    @NotNull(message = "Customer ID is required")
    private Integer customerId;

    @NotNull(message = "Shipping contact mechanism ID is required")
    private Integer shippingContactMechId;

    @NotNull(message = "Billing contact mechanism ID is required")
    private Integer billingContactMechId;

    @NotNull(message = "At least one order item is required")
    @Size(min = 1, message = "Order must contain at least one item")
    private List<OrderItemRequest> orderItems;
}