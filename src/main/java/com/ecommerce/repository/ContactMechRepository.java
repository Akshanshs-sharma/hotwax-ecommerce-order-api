// ContactMechRepository.java
package com.ecommerce.repository;

import com.ecommerce.entity.ContactMech;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactMechRepository extends JpaRepository<ContactMech, Integer> {
}