package com.example.demo.repository.order;

import com.example.demo.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link OrderItem} entities.
 * Provides standard CRUD, pagination, and sorting operations.
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    // Additional custom query methods can be defined here if needed
}