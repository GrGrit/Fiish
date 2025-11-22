package com.example.veebilehekala.controller.cartItem;

import lombok.Data;
@Data
public class AddToCartDto {
    private Integer shopItemId;
    private Integer quantity = 1;
}
