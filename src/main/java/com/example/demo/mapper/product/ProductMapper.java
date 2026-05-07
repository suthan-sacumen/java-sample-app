package com.example.demo.mapper.product;

import com.example.demo.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

/**
 * MyBatis mapper interface for Product entity.
 * Provides standard CRUD operations and custom queries.
 */
@Mapper
public interface ProductMapper {

    @Select("SELECT id, name, description, price, stock, created_at, updated_at FROM products WHERE id = #{id}")
    @Results(id = "productResultMap", value = {
        @Result(property = "id", column = "id", id = true),
        @Result(property = "name", column = "name"),
        @Result(property = "description", column = "description"),
        @Result(property = "price", column = "price"),
        @Result(property = "stock", column = "stock"),
        @Result(property = "createdAt", column = "created_at"),
        @Result(property = "updatedAt", column = "updated_at")
    })
    Optional<Product> findById(@Param("id") Long id);

    @Select("SELECT id, name, description, price, stock, created_at, updated_at FROM products")
    @ResultMap("productResultMap")
    List<Product> findAll();

    @Insert("INSERT INTO products (name, description, price, stock, created_at, updated_at) " +
            "VALUES (#{name}, #{description}, #{price}, #{stock}, #{createdAt}, #{updatedAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Product product);

    @Update("UPDATE products SET name = #{name}, description = #{description}, price = #{price}, " +
            "stock = #{stock}, updated_at = #{updatedAt} WHERE id = #{id}")
    int update(Product product);

    @Delete("DELETE FROM products WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    @Select("SELECT id, name, description, price, stock, created_at, updated_at FROM products WHERE name LIKE CONCAT('%', #{name}, '%')")
    @ResultMap("productResultMap")
    List<Product> searchByName(@Param("name") String name);
}