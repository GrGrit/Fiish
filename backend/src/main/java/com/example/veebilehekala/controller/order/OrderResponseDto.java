package com.example.veebilehekala.controller.order;

import com.example.veebilehekala.controller.orderitem.OrderItemResponseDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class OrderResponseDto {

    private Integer id;
    private String customerName;
    private float price;
    private Integer couponId;
    private LocalDateTime timestamp;

    private List<OrderItemResponseDto> items;
}
