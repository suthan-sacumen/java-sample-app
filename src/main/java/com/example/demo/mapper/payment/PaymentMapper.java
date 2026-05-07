package com.example.demo.mapper.payment;

import com.example.demo.entity.Payment;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface PaymentMapper {

    @Select("SELECT * FROM payment WHERE id = #{id}")
    Optional<Payment> findById(@Param("id") Long id);

    @Select("SELECT * FROM payment WHERE order_id = #{orderId}")
    List<Payment> findByOrderId(@Param("orderId") Long orderId);

    @Insert("INSERT INTO payment (order_id, amount, status, created_at) VALUES (#{orderId}, #{amount}, #{status}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Payment payment);

    @Update("UPDATE payment SET amount = #{amount}, status = #{status} WHERE id = #{id}")
    int update(Payment payment);

    @Delete("DELETE FROM payment WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    @Select("SELECT * FROM payment")
    List<Payment> findAll();
}