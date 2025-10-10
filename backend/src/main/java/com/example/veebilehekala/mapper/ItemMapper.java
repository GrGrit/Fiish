package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.cartItem.ItemResponseDto;
import com.example.veebilehekala.repository.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ItemMapper {
    @Mapping(source = "name", target = "itemName")
    ItemResponseDto mapToDto(Item item);
}
