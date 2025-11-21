package com.example.veebilehekala.controller.shopItem;

import lombok.Data;

@Data
public class ShopItemDto {
    private Integer id;
    private String name;
    private String description;
    private float price;
    private Integer category_id;
    private String categoryName;

}
