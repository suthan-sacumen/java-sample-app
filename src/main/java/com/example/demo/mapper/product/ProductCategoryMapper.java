package com.example.demo.mapper.product;

import com.example.demo.model.ProductCategory;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * MyBatis mapper interface for ProductCategory entity.
 * Provides CRUD operations and custom queries.
 */
@Mapper
public interface ProductCategoryMapper {

    /**
     * Retrieves a product category by its unique identifier.
     *
     * @param id the category ID
     * @return the matching ProductCategory or null if not found
     */
    @Select("SELECT id, name, description, parent_id, created_at, updated_at FROM product_category WHERE id = #{id}")
    @Results(id = "productCategoryResultMap", value = {
        @Result(property = "id", column = "id", id = true),
        @Result(property = "name", column = "name"),
        @Result(property = "description", column = "description"),
        @Result(property = "parentId", column = "parent_id"),
        @Result(property = "createdAt", column = "created_at"),
        @Result(property = "updatedAt", column = "updated_at")
    })
    ProductCategory findById(@Param("id") Long id);

    /**
     * Returns all product categories ordered by name.
     *
     * @return list of all categories
     */
    @Select("SELECT id, name, description, parent_id, created_at, updated_at FROM product_category ORDER BY name")
    @ResultMap("productCategoryResultMap")
    List<ProductCategory> findAll();

    /**
     * Inserts a new product category. The generated ID is set back on the object.
     *
     * @param category the category to insert
     * @return number of rows affected
     */
    @Insert("INSERT INTO product_category (name, description, parent_id, created_at, updated_at) " +
            "VALUES (#{name}, #{description}, #{parentId}, #{createdAt}, #{updatedAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(ProductCategory category);

    /**
     * Updates an existing product category by its ID.
     *
     * @param category the category with updated fields
     * @return number of rows affected
     */
    @Update("UPDATE product_category SET name = #{name}, description = #{description}, " +
            "parent_id = #{parentId}, updated_at = #{updatedAt} WHERE id = #{id}")
    int update(ProductCategory category);

    /**
     * Deletes a product category by its ID.
     *
     * @param id the category ID
     * @return number of rows affected
     */
    @Delete("DELETE FROM product_category WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    /**
     * Finds all child categories for a given parent ID.
     *
     * @param parentId the parent category ID
     * @return list of child categories
     */
    @Select("SELECT id, name, description, parent_id, created_at, updated_at FROM product_category WHERE parent_id = #{parentId}")
    @ResultMap("productCategoryResultMap")
    List<ProductCategory> findByParentId(@Param("parentId") Long parentId);
}