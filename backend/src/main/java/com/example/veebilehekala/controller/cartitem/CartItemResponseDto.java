package com.example.veebilehekala.controller.cartitem;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemResponseDto {
    private Integer id;
    private Long userId;
    private Integer shopItemId;
    private String name;
    private String description;
    private Float price;
    private Integer quantity;
    private Float totalPrice;
    private String productUrl;
}
