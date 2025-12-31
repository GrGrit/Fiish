package com.example.veebilehekala.controller.orderitem;

import lombok.Builder;
import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
public class CreateOrderItemDto {

    @Schema(description = "Shop item ID", example = "3")
    @NotNull(message = "Shop item ID is required")
    private Integer shopItemId;

    @Schema(description = "Quantity of the item", example = "2")
    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
}
