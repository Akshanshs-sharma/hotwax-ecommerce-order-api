package com.ecommerce.service;

import com.ecommerce.dto.*;
import com.ecommerce.entity.*;
import com.ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderHeaderRepository orderHeaderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CustomerRepository customerRepository;
    private final ContactMechRepository contactMechRepository;
    private final ProductRepository productRepository;

    // 1. Create new order (POST /orders)
    @Transactional
    public Integer createOrder(OrderRequest request) {
        // Validate customer exists
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + request.getCustomerId()));

        // Validate shipping contact mech
        ContactMech shipping = contactMechRepository.findById(request.getShippingContactMechId())
                .orElseThrow(() -> new RuntimeException("Shipping contact not found: " + request.getShippingContactMechId()));

        // Validate billing contact mech
        ContactMech billing = contactMechRepository.findById(request.getBillingContactMechId())
                .orElseThrow(() -> new RuntimeException("Billing contact not found: " + request.getBillingContactMechId()));

        // Create header
        OrderHeader header = new OrderHeader();
        header.setOrderDate(request.getOrderDate());
        header.setCustomerId(customer.getCustomerId());
        header.setShippingContactMechId(shipping.getContactMechId());
        header.setBillingContactMechId(billing.getContactMechId());

        OrderHeader savedHeader = orderHeaderRepository.save(header);

        // Add items
        for (OrderItemRequest itemReq : request.getOrderItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemReq.getProductId()));

            OrderItem item = new OrderItem();
            item.setOrderId(savedHeader.getOrderId());
            item.setProductId(product.getProductId());
            item.setQuantity(itemReq.getQuantity());
            item.setStatus(itemReq.getStatus());

            orderItemRepository.save(item);
        }

        return savedHeader.getOrderId();
    }

    // 2. Get order details (GET /orders/{orderId})
    public OrderResponse getOrder(Integer orderId) {
        OrderHeader header = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        // Build response
        OrderResponse response = new OrderResponse();
        response.setOrderId(header.getOrderId());
        response.setOrderDate(header.getOrderDate());

        // Customer name
        Customer customer = customerRepository.findById(header.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found for order"));
        response.setCustomerName(customer.getFirstName() + " " + customer.getLastName());

        // Shipping address
        ContactMech shipping = contactMechRepository.findById(header.getShippingContactMechId())
                .orElseThrow(() -> new RuntimeException("Shipping address not found"));
        response.setShippingAddress(shipping.getStreetAddress() + ", " + shipping.getCity() + ", " +
                shipping.getState() + " " + shipping.getPostalCode());

        // Billing address
        ContactMech billing = contactMechRepository.findById(header.getBillingContactMechId())
                .orElseThrow(() -> new RuntimeException("Billing address not found"));
        response.setBillingAddress(billing.getStreetAddress() + ", " + billing.getCity() + ", " +
                billing.getState() + " " + billing.getPostalCode());

        // Items
        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);
        List<OrderItemResponse> itemResponses = items.stream().map(item -> {
            OrderItemResponse ir = new OrderItemResponse();
            ir.setSeqId(item.getOrderItemSeqId());

            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found in order item"));
            ir.setProductName(product.getProductName());

            ir.setQuantity(item.getQuantity());
            ir.setStatus(item.getStatus());
            return ir;
        }).collect(Collectors.toList());

        response.setItems(itemResponses);
        return response;
    }

    // 3. Update order header (PUT /orders/{orderId}) - addresses only
    @Transactional
    public OrderHeader updateOrder(Integer orderId, OrderUpdateRequest request) {
        OrderHeader header = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        if (request.getShippingContactMechId() != null) {
            contactMechRepository.findById(request.getShippingContactMechId())
                    .orElseThrow(() -> new RuntimeException("Invalid shipping contact ID"));
            header.setShippingContactMechId(request.getShippingContactMechId());
        }

        if (request.getBillingContactMechId() != null) {
            contactMechRepository.findById(request.getBillingContactMechId())
                    .orElseThrow(() -> new RuntimeException("Invalid billing contact ID"));
            header.setBillingContactMechId(request.getBillingContactMechId());
        }

        return orderHeaderRepository.save(header);
    }

    // 4. Delete order (DELETE /orders/{orderId})
    @Transactional
    public void deleteOrder(Integer orderId) {
        if (!orderHeaderRepository.existsById(orderId)) {
            throw new RuntimeException("Order not found: " + orderId);
        }
        
        // Delete all items for this order first
        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);
        orderItemRepository.deleteAll(items);
        
        // Then delete header
        orderHeaderRepository.deleteById(orderId);
    }

    // 5. Add item to existing order (POST /orders/{orderId}/items)
    @Transactional
    public OrderItem addItem(Integer orderId, OrderItemRequest request) {
        OrderHeader header = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found: " + request.getProductId()));

        OrderItem item = new OrderItem();
        item.setOrderId(orderId);
        item.setProductId(product.getProductId());
        item.setQuantity(request.getQuantity());
        item.setStatus(request.getStatus());

        return orderItemRepository.save(item);
    }

    // 6. Update item (PUT /orders/{orderId}/items/{seqId})
    @Transactional
    public OrderItem updateItem(Integer orderId, Integer seqId, OrderItemUpdateRequest request) {
        // Find item by orderId + seqId (manual query since no composite PK)
        OrderItem item = orderItemRepository.findByOrderIdAndOrderItemSeqId(orderId, seqId)
                .orElseThrow(() -> new RuntimeException("Item not found: " + orderId + "-" + seqId));

        if (request.getQuantity() != null) {
            item.setQuantity(request.getQuantity());
        }
        if (request.getStatus() != null) {
            item.setStatus(request.getStatus());
        }

        return orderItemRepository.save(item);
    }

    // 7. Delete item (DELETE /orders/{orderId}/items/{seqId})
    @Transactional
    public void deleteItem(Integer orderId, Integer seqId) {
        // Find and delete item by orderId + seqId
        OrderItem item = orderItemRepository.findByOrderIdAndOrderItemSeqId(orderId, seqId)
                .orElseThrow(() -> new RuntimeException("Item not found: " + orderId + "-" + seqId));
        
        orderItemRepository.delete(item);
    }
}