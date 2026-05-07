package com.example.demo.repository.order;

import com.example.demo.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    List<Order> findByCustomerId(Long customerId);

    List<Order> findByStatus(Order.Status status);

    List<Order> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT o FROM Order o WHERE o.customerId = :customerId AND o.status = :status")
    List<Order> findByCustomerAndStatus(@Param("customerId") Long customerId, @Param("status") Order.Status status);

    @Query("SELECT o FROM Order o WHERE o.totalAmount > :minAmount")
    List<Order> findOrdersWithAmountGreaterThan(@Param("minAmount") java.math.BigDecimal minAmount);

    long countByStatus(Order.Status status);

    void deleteByOrderNumber(String orderNumber);
}