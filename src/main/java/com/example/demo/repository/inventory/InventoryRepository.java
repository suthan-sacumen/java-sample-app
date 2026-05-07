package com.example.demo.repository.inventory;

import com.example.demo.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for {@link Inventory} entities.
 * Provides standard CRUD operations and custom query methods for inventory management.
 */
@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    /**
     * Finds an inventory record by its unique stock keeping unit (SKU).
     *
     * @param sku the SKU to search for
     * @return an Optional containing the inventory if found
     */
    Optional<Inventory> findBySku(String sku);

    /**
     * Retrieves all inventory items associated with a specific product ID.
     *
     * @param productId the product identifier
     * @return list of inventory entries for the given product
     */
    @Query("SELECT i FROM Inventory i WHERE i.productId = :productId")
    List<Inventory> findAllByProductId(@Param("productId") Long productId);

    /**
     * Counts the number of inventory entries with a quantity below a given threshold.
     *
     * @param threshold the low-stock threshold
     * @return count of items with quantity less than the threshold
     */
    long countByQuantityLessThan(int threshold);

    /**
     * Finds all inventory records located in a specific warehouse.
     *
     * @param warehouse location code
     * @return list of inventory entries in that warehouse
     */
    List<Inventory> findByWarehouse(String warehouse);

    /**
     * Checks if an inventory record exists for a given SKU.
     *
     * @param sku the SKU to check
     * @return true if an inventory record exists with the given SKU
     */
    boolean existsBySku(String sku);
}