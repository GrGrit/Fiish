package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.ShopItemResponseDto;
import com.example.veebilehekala.repository.ShopItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface ShopItemMapper {
    ShopItemResponseDto mapToDto(ShopItem shopItem);
}
