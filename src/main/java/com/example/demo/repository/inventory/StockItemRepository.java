package com.example.demo.repository.inventory;

import com.example.demo.domain.inventory.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockItemRepository extends JpaRepository<StockItem, Long> {

    Optional<StockItem> findBySku(String sku);

    List<StockItem> findByProductId(Long productId);

    List<StockItem> findByWarehouseIdAndQuantityGreaterThan(Long warehouseId, int quantity);

    List<StockItem> findByQuantityLessThan(int threshold);
}