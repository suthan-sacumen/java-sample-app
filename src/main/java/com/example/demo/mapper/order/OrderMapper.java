package com.example.demo.mapper.order;

import com.example.demo.entity.order.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

/**
 * MyBatis mapper interface for Order entity.
 * Provides SQL mapping for common CRUD operations and custom queries.
 */
@Mapper
@Repository
public interface OrderMapper {

    @Insert("INSERT INTO orders (id, customer_id, order_date, status, total_amount, created_at, updated_at) " +
            "VALUES (#{id}, #{customerId}, #{orderDate}, #{status}, #{totalAmount}, #{createdAt}, #{updatedAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    @Select("SELECT id, customer_id, order_date, status, total_amount, created_at, updated_at " +
            "FROM orders WHERE id = #{id}")
    Optional<Order> findById(Long id);

    @Select("SELECT id, customer_id, order_date, status, total_amount, created_at, updated_at " +
            "FROM orders WHERE customer_id = #{customerId} ORDER BY order_date DESC")
    List<Order> findByCustomerId(@Param("customerId") Long customerId);

    @Update("UPDATE orders SET status = #{status}, total_amount = #{totalAmount}, updated_at = #{updatedAt} " +
            "WHERE id = #{id}")
    int update(Order order);

    @Delete("DELETE FROM orders WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    @Select("SELECT id, customer_id, order_date, status, total_amount, created_at, updated_at " +
            "FROM orders WHERE status = #{status}")
    List<Order> findByStatus(@Param("status") String status);
}