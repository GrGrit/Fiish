package com.example.veebilehekala.controller;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ItemDto {

    private Integer itemId;
    private String itemName;
    private String itemDescription;
    private BigDecimal itemPrice;

}
