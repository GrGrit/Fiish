package com.example.veebilehekala.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.example.veebilehekala.controller.shopitem.ShopItemResponseDto;
import com.example.veebilehekala.entity.ShopItem;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface ShopItemMapper {
    ShopItemResponseDto mapToDto(ShopItem shopItem);
}
