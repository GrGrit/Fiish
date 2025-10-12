package com.example.veebilehekala.controller.cartItem;

import lombok.Data;
@Data
public class AddToCartDto {
    private Long userId;
    private Integer shopItemId;
    private Integer quantity = 1;
}
