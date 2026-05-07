package com.example.demo.controller;

import com.example.demo.dto.InventoryItemRequest;
import com.example.demo.dto.InventoryItemResponse;
import com.example.demo.service.InventoryService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for inventory management operations.
 * Provides endpoints to create, read, update, and delete inventory items.
 */
@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private static final Logger LOGGER = LoggerFactory.getLogger(InventoryController.class);

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * Retrieves all inventory items.
     *
     * @return list of all inventory items
     */
    @GetMapping
    public ResponseEntity<List<InventoryItemResponse>> getAllItems() {
        LOGGER.info("Fetching all inventory items");
        List<InventoryItemResponse> items = inventoryService.getAllItems();
        return ResponseEntity.ok(items);
    }

    /**
     * Retrieves a single inventory item by its unique identifier.
     *
     * @param id the item ID
     * @return the inventory item if found
     */
    @GetMapping("/{id}")
    public ResponseEntity<InventoryItemResponse> getItemById(@PathVariable Long id) {
        LOGGER.info("Fetching inventory item with id: {}", id);
        InventoryItemResponse item = inventoryService.getItemById(id);
        return ResponseEntity.ok(item);
    }

    /**
     * Creates a new inventory item.
     *
     * @param request the item data transfer object containing item details
     * @return the created inventory item with its assigned ID
     */
    @PostMapping
    public ResponseEntity<InventoryItemResponse> createItem(@Valid @RequestBody InventoryItemRequest request) {
        LOGGER.info("Creating new inventory item: {}", request);
        InventoryItemResponse createdItem = inventoryService.createItem(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
    }

    /**
     * Updates an existing inventory item.
     *
     * @param id      the ID of the item to update
     * @param request the updated item data
     * @return the updated inventory item
     */
    @PutMapping("/{id}")
    public ResponseEntity<InventoryItemResponse> updateItem(@PathVariable Long id,
                                                            @Valid @RequestBody InventoryItemRequest request) {
        LOGGER.info("Updating inventory item with id: {}", id);
        InventoryItemResponse updatedItem = inventoryService.updateItem(id, request);
        return ResponseEntity.ok(updatedItem);
    }

    /**
     * Deletes an inventory item by its ID.
     *
     * @param id the ID of the item to delete
     * @return no content response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        LOGGER.info("Deleting inventory item with id: {}", id);
        inventoryService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}