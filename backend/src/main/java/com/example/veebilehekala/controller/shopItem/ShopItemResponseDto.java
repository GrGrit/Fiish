package com.example.veebilehekala.controller.shopItem;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ShopItemResponseDto {
    private Integer id;
    private String name;
    private String description;
    private float price;
    private Integer category_id;
    private String categoryName;

}
