package com.example.veebilehekala.controller.cartItem;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ItemResponseDto {
    private Integer itemId;
    private String itemName;
    private String itemDescription;
    private BigDecimal itemPrice;
}
