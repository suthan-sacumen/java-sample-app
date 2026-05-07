package com.example.demo.service.product;

import com.example.demo.dto.ProductDto;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing products.
 * Provides CRUD operations and business logic for the product domain.
 */
public interface ProductService {

    /**
     * Creates a new product.
     *
     * @param productDto the product data transfer object containing product details
     * @return the created product DTO with generated ID
     * @throws IllegalArgumentException if the product data is invalid
     */
    ProductDto createProduct(ProductDto productDto);

    /**
     * Retrieves a product by its unique identifier.
     *
     * @param id the product ID
     * @return an Optional containing the product DTO if found, empty otherwise
     */
    Optional<ProductDto> getProductById(Long id);

    /**
     * Retrieves all products.
     *
     * @return a list of all product DTOs
     */
    List<ProductDto> getAllProducts();

    /**
     * Updates an existing product.
     *
     * @param id the ID of the product to update
     * @param productDto the updated product data
     * @return the updated product DTO
     * @throws jakarta.persistence.EntityNotFoundException if the product does not exist
     */
    ProductDto updateProduct(Long id, ProductDto productDto);

    /**
     * Deletes a product by its ID.
     *
     * @param id the product ID
     * @throws jakarta.persistence.EntityNotFoundException if the product does not exist
     */
    void deleteProduct(Long id);

    /**
     * Searches for products by name containing the given keyword.
     *
     * @param keyword the search keyword
     * @return a list of matching product DTOs
     */
    List<ProductDto> searchProductsByName(String keyword);
}