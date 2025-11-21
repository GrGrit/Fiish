package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.cartItem.CartItemResponseDto;
import com.example.veebilehekala.repository.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    @Mapping(target = "shopItemId", source = "shopItem.id")
    @Mapping(target = "name", source = "shopItem.name")
    @Mapping(target = "description", source = "shopItem.description")
    @Mapping(target = "price", source = "shopItem.price")

    CartItemResponseDto toResponseDto(CartItem item);
}
