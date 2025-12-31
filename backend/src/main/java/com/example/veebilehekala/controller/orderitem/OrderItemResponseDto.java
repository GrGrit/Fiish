package com.example.veebilehekala.controller.orderitem;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class OrderItemResponseDto {

    private Integer id;
    private Integer shopItemId;
    private String productName;
    private String productCategory;
    private double unitPrice;
    private int quantity;
}
