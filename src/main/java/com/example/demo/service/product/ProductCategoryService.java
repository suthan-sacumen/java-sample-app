package com.example.demo.service.product;

import com.example.demo.model.ProductCategory;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing product categories.
 * Provides CRUD operations and adheres to microservice API design principles.
 */
@Validated
public interface ProductCategoryService {

    /**
     * Retrieves all product categories.
     *
     * @return list of all product categories, never null (may be empty)
     */
    List<ProductCategory> getAllCategories();

    /**
     * Retrieves a product category by its unique identifier.
     *
     * @param id the category ID, must not be null
     * @return an Optional containing the found category, or empty if not found
     */
    Optional<ProductCategory> getCategoryById(@NotNull Long id);

    /**
     * Creates a new product category.
     *
     * @param category the category to create, must pass validation
     * @return the created category with generated ID
     */
    ProductCategory createCategory(@Valid @NotNull ProductCategory category);

    /**
     * Updates an existing product category.
     *
     * @param id       the ID of the category to update, must not be null
     * @param category the updated category data, must pass validation
     * @return the updated category
     */
    ProductCategory updateCategory(@NotNull Long id, @Valid @NotNull ProductCategory category);

    /**
     * Deletes a product category by its ID.
     *
     * @param id the ID of the category to delete, must not be null
     */
    void deleteCategory(@NotNull Long id);
}