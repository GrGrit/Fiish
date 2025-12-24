package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.orderitem.OrderItemResponseDto;
import com.example.veebilehekala.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface OrderItemMapper {
    OrderItemResponseDto mapToDto(OrderItem orderItem);
}
