package com.example.veebilehekala.controller.cartitem;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class AddToCartDto {
    @Schema(description = "Shop item id", example = "1")
    private Integer shopItemId;
    @Schema(description = "Quantity", example = "1")
    private Integer quantity = 1;
}
