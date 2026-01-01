package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.review.ReviewResponseDto;
import com.example.veebilehekala.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReviewMapper {
    @Mapping(source = "shopItem.name", target = "shopItemName")
    @Mapping(target = "customerName", source = "customer.name")
    @Mapping(target = "shopItemId", source = "shopItem.id")
    ReviewResponseDto mapToDTO(Review review);

}
