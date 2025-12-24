package com.example.veebilehekala.controller.order;

import com.example.veebilehekala.controller.orderitem.CreateOrderItemDto;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Data
public class CreateOrderDto {

    @Schema(description = "Customer Name", example = "Steve")
    @NotNull(message = "Customer Name is required")
    private String customerName;

    @Schema(description = "Optional coupon ID", example = "1")
    private Integer couponId;

    @Schema(description = "Order items")
    @NotEmpty
    private List<CreateOrderItemDto> items;
}
