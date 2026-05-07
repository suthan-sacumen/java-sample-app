package com.example.demo.dto.inventory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Data Transfer Object that represents a warehouse summary response.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseResponse {

    private Long id;
    private String name;
    private String location;
    private String address;
    private BigDecimal totalCapacity;
    private BigDecimal usedCapacity;
    private String status;
    private String managerName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}