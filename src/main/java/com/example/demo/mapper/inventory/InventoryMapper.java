package com.example.demo.mapper.inventory;

import com.example.demo.model.Inventory;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

/**
 * MyBatis mapper interface for Inventory entity.
 * Provides CRUD operations and custom queries for inventory management.
 */
@Mapper
public interface InventoryMapper {

    @Select("SELECT id, product_id, quantity, location, last_updated FROM inventory WHERE id = #{id}")
    @Results(id = "inventoryResultMap", value = {
            @Result(property = "id", column = "id", id = true),
            @Result(property = "productId", column = "product_id"),
            @Result(property = "quantity", column = "quantity"),
            @Result(property = "location", column = "location"),
            @Result(property = "lastUpdated", column = "last_updated")
    })
    Optional<Inventory> findById(Long id);

    @Select("SELECT id, product_id, quantity, location, last_updated FROM inventory WHERE product_id = #{productId}")
    @ResultMap("inventoryResultMap")
    Optional<Inventory> findByProductId(String productId);

    @Select("SELECT id, product_id, quantity, location, last_updated FROM inventory")
    @ResultMap("inventoryResultMap")
    List<Inventory> findAll();

    @Insert("INSERT INTO inventory (product_id, quantity, location, last_updated) " +
            "VALUES (#{productId}, #{quantity}, #{location}, #{lastUpdated})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Inventory inventory);

    @Update("UPDATE inventory SET product_id = #{productId}, quantity = #{quantity}, " +
            "location = #{location}, last_updated = #{lastUpdated} WHERE id = #{id}")
    int update(Inventory inventory);

    @Delete("DELETE FROM inventory WHERE id = #{id}")
    int deleteById(Long id);

    @Select("SELECT COUNT(*) FROM inventory WHERE product_id = #{productId}")
    boolean existsByProductId(String productId);
}