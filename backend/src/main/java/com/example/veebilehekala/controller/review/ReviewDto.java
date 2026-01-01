package com.example.veebilehekala.controller.review;

import lombok.Builder;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Data
@Builder
public class ReviewDto {
    @NotBlank(message = "Customer name is required")
    private String customerName;
    @NotNull(message = "Shop item id is required")
    private Integer shopItemId;
    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be between 1 and 5")
    @Max(value = 5, message = "Rating must be between 1 and 5")
    private Integer rating;
    private String comment;
}
