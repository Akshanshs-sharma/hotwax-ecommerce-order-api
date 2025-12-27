package com.ecommerce.controller;

import com.ecommerce.dto.*;
import com.ecommerce.entity.OrderHeader;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // 1. Create an Order (POST /orders)
    @PostMapping
    public ResponseEntity<Integer> createOrder(@Valid @RequestBody OrderRequest request) {
        Integer orderId = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(orderId);
    }

    // 2. Retrieve Order Details (GET /orders/{orderId})
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Integer orderId) {
        OrderResponse response = orderService.getOrder(orderId);
        return ResponseEntity.ok(response);
    }

    // 3. Update Order (PUT /orders/{orderId}) – addresses mainly
    @PutMapping("/{orderId}")
    public ResponseEntity<OrderHeader> updateOrder(
            @PathVariable Integer orderId,
            @Valid @RequestBody OrderUpdateRequest request) {
        OrderHeader updated = orderService.updateOrder(orderId, request);
        return ResponseEntity.ok(updated);
    }

    // 4. Delete Order (DELETE /orders/{orderId})
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Integer orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    // 5. Add Order Item (POST /orders/{orderId}/items)
    @PostMapping("/{orderId}/items")
    public ResponseEntity<OrderItem> addItem(
            @PathVariable Integer orderId,
            @Valid @RequestBody OrderItemRequest request) {
        OrderItem savedItem = orderService.addItem(orderId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    // 6. Update Order Item (PUT /orders/{orderId}/items/{seqId})
    @PutMapping("/{orderId}/items/{seqId}")
    public ResponseEntity<OrderItem> updateItem(
            @PathVariable Integer orderId,
            @PathVariable Integer seqId,
            @Valid @RequestBody OrderItemUpdateRequest request) {
        OrderItem updatedItem = orderService.updateItem(orderId, seqId, request);
        return ResponseEntity.ok(updatedItem);
    }

    // 7. Delete Order Item (DELETE /orders/{orderId}/items/{seqId})
    @DeleteMapping("/{orderId}/items/{seqId}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable Integer orderId,
            @PathVariable Integer seqId) {
        orderService.deleteItem(orderId, seqId);
        return ResponseEntity.noContent().build();
    }
}