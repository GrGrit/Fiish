package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.cartItem.CartItemResponseDto;
import com.example.veebilehekala.controller.shopItem.ShopItemResponseDto;
import com.example.veebilehekala.repository.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    @Mapping(target = "totalPrice", expression = "java(item.getPrice() * item.getQuantity())")
    CartItemResponseDto toResponseDto(CartItem item);

    @Mapping(target = "id", ignore = true)
    // It did not work properly otherwise(If account registration is complete then I will fix everything)
    @Mapping(source = "shopItem.id", target = "shopItemId")
    @Mapping(source = "userId", target = "userId")
    @Mapping(source = "quantity", target = "quantity")
    @Mapping(source = "shopItem.name", target = "name")
    @Mapping(source = "shopItem.description", target = "description")
    @Mapping(source = "shopItem.price", target = "price")
    CartItem fromShopItem(ShopItemResponseDto shopItem, Long userId, Integer quantity);
}
