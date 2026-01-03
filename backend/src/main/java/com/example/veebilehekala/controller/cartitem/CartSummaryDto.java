package com.example.veebilehekala.controller.cartitem;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CartSummaryDto {
    private float subtotal;
    private float discount;
    private float total;
    private String couponCode;
}
