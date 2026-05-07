package com.example.demo.dto.shipping;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentRequest {

    @NotBlank(message = "Origin address is required")
    private String originAddress;

    @NotBlank(message = "Destination address is required")
    private String destinationAddress;

    @NotEmpty(message = "At least one item is required")
    @Valid
    private List<ShipmentItem> items;

    @NotNull(message = "Total weight is required")
    @Positive(message = "Total weight must be positive")
    private Double totalWeightKg;

    private String specialInstructions;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ShipmentItem {

        @NotBlank(message = "Item name is required")
        private String name;

        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be positive")
        private Integer quantity;

        @NotNull(message = "Weight per unit is required")
        @Positive(message = "Weight per unit must be positive")
        private Double weightPerUnitKg;
    }
}