package com.example.demo.service.inventory;

import com.example.demo.domain.InventoryItem;
import com.example.demo.exception.InsufficientStockException;
import com.example.demo.exception.InventoryNotFoundException;
import com.example.demo.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of InventoryService providing core inventory management operations.
 * This is a clean production-quality service without intentional vulnerabilities.
 */
@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InventoryItem> findById(Long id) {
        return inventoryRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public int getAvailableQuantity(Long itemId) {
        return inventoryRepository.findById(itemId)
                .map(InventoryItem::getQuantity)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory item not found with id: " + itemId));
    }

    @Override
    @Transactional
    public void decreaseStock(Long itemId, int quantity) {
        InventoryItem item = inventoryRepository.findById(itemId)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory item not found with id: " + itemId));

        if (item.getQuantity() < quantity) {
            throw new InsufficientStockException("Insufficient stock for item " + itemId +
                    ". Available: " + item.getQuantity() + ", requested: " + quantity);
        }

        item.setQuantity(item.getQuantity() - quantity);
        inventoryRepository.save(item);
    }

    @Override
    @Transactional
    public void increaseStock(Long itemId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to increase must be positive");
        }

        InventoryItem item = inventoryRepository.findById(itemId)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory item not found with id: " + itemId));

        item.setQuantity(item.getQuantity() + quantity);
        inventoryRepository.save(item);
    }

    @Override
    @Transactional
    public InventoryItem createInventoryItem(InventoryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Inventory item cannot be null");
        }
        if (item.getId() != null) {
            throw new IllegalArgumentException("New item must not have an id");
        }
        return inventoryRepository.save(item);
    }

    @Override
    @Transactional
    public InventoryItem updateInventoryItem(Long id, InventoryItem itemDetails) {
        InventoryItem existing = inventoryRepository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory item not found with id: " + id));

        existing.setName(itemDetails.getName());
        existing.setDescription(itemDetails.getDescription());
        existing.setPrice(itemDetails.getPrice());
        existing.setQuantity(itemDetails.getQuantity());

        return inventoryRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteInventoryItem(Long id) {
        if (!inventoryRepository.existsById(id)) {
            throw new InventoryNotFoundException("Inventory item not found with id: " + id);
        }
        inventoryRepository.deleteById(id);
    }
}