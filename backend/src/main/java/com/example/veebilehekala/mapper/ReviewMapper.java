package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.review.ReviewResponseDto;
import com.example.veebilehekala.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)

public interface ReviewMapper {
    ReviewResponseDto mapToDTO(Review review);

}
