package com.ecommerce.repository;

import com.ecommerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// Add these two methods to your existing OrderItemRepository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
    List<OrderItem> findByOrderId(Integer orderId);

    // For update/delete item - find by both orderId and seqId
    Optional<OrderItem> findByOrderIdAndOrderItemSeqId(Integer orderId, Integer orderItemSeqId);
    
    // Optional: for delete all items by order
    void deleteByOrderId(Integer orderId);
}