package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.order.OrderResponseDto;
import com.example.veebilehekala.controller.orderitem.OrderItemResponseDto;
import com.example.veebilehekala.entity.Order;
import com.example.veebilehekala.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface OrderMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "couponId", source = "coupon.id")
    @Mapping(target = "items", source = "items")
    OrderResponseDto toDto(Order order);

    // Nested mapping for OrderItem
    @Mapping(target = "shopItemId", source = "shopItem.id")
    OrderItemResponseDto toDto(OrderItem item);

    // Needed for mapping lists of items automatically
    List<OrderItemResponseDto> toDtoList(List<OrderItem> items);
}
