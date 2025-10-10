package com.example.veebilehekala.controller.cartItem;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ItemDto {

    private Integer itemId;
    private String itemName;
    private String itemDescription;
    private BigDecimal itemPrice;

}
