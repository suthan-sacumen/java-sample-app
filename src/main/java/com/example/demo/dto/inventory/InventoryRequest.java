package com.example.demo.dto.inventory;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InventoryRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Product SKU must not be blank")
    @JsonProperty("product_sku")
    private String productSku;

    @NotNull(message = "Quantity must not be null")
    @Positive(message = "Quantity must be positive")
    @JsonProperty("quantity")
    private Integer quantity;

    @NotBlank(message = "Warehouse ID must not be blank")
    @JsonProperty("warehouse_id")
    private String warehouseId;

    @NotNull(message = "Operation must not be null")
    @JsonProperty("operation")
    private Operation operation;

    @JsonProperty("reason")
    private String reason;

    public enum Operation {
        ADD,
        REMOVE,
        SET
    }
}