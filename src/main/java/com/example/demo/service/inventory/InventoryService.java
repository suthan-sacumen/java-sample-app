package com.example.demo.service.inventory;

import java.util.Map;
import java.util.Optional;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import com.example.demo.exception.InsufficientStockException;

/**
 * Service interface for managing product inventory.
 * Provides operations to check availability, reserve and release stock,
 * update stock levels, and query current inventory status.
 */
public interface InventoryService {

    /**
     * Checks whether the requested quantity of a product is available
     * without actually reserving it.
     *
     * @param productId the product identifier (must not be blank)
     * @param quantity  the desired quantity (must be at least 1)
     * @return true if stock is sufficient, false otherwise
     */
    boolean isAvailable(@NotBlank String productId, @Min(