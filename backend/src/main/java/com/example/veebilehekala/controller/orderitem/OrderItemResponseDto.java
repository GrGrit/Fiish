package com.example.veebilehekala.controller.orderitem;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItemResponseDto {

    private Integer id;
    private Integer shopItemId;      // nullable if item deleted
    private String productName;
    private String productCategory;
    private double unitPrice;
    private int quantity;
}
