package com.example.demo.mapper.order;

import com.example.demo.entity.order.OrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderItemMapper {

    @Select("SELECT * FROM order_item WHERE id = #{id}")
    OrderItem findById(@Param("id") Long id);

    @Select("SELECT * FROM order_item WHERE order_id = #{orderId}")
    List<OrderItem> findByOrderId(@Param("orderId") Long orderId);

    @Insert("INSERT INTO order_item (order_id, product_id, quantity, unit_price) VALUES (#{orderId}, #{productId}, #{quantity}, #{unitPrice})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OrderItem orderItem);

    @Update("UPDATE order_item SET quantity = #{quantity}, unit_price = #{unitPrice} WHERE id = #{id}")
    int update(OrderItem orderItem);

    @Delete("DELETE FROM order_item WHERE id = #{id}")
    int deleteById(@Param("id") Long id);
}