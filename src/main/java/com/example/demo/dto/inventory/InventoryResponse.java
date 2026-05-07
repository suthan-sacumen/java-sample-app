package com.example.demo.dto.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponse {

    @JsonProperty("product_id")
    private String productId;

    private int quantity;

    private String location;

    @JsonProperty("last_updated")
    private LocalDateTime lastUpdated;
}