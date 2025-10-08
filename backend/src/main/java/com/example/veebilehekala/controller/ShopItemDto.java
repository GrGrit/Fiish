package com.example.veebilehekala.controller;

import lombok.Data;

@Data
public class ShopItemDto {
    private Integer id;
    private String name;
    private String description;
    private float price;
}
