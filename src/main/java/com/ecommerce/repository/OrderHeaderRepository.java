// OrderHeaderRepository.java
package com.ecommerce.repository;

import com.ecommerce.entity.OrderHeader;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderHeaderRepository extends JpaRepository<OrderHeader, Integer> {
}