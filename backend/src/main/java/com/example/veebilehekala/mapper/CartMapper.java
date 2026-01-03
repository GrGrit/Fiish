package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.cartitem.CartSummaryDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartMapper {
    
    // Static method for calculated DTO
    static CartSummaryDto toSummaryDto(float subtotal, float discount, String couponCode) {
        float total = subtotal - discount;
        return CartSummaryDto.builder()
                .subtotal(subtotal)
                .discount(discount)
                .total(total)
                .couponCode(couponCode)
                .build();
    }
}