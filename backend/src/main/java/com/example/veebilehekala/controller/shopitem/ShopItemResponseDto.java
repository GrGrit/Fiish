package com.example.veebilehekala.controller.shopitem;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ShopItemResponseDto {
    private Integer id;
    private String name;
    private String description;
    private float price;
    private Integer categoryId;
    private String categoryName;
    private String productUrl;
}
