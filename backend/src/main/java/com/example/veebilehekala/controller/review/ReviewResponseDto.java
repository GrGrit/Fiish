package com.example.veebilehekala.controller.review;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
public class ReviewResponseDto {
    private Integer id;
    private String customerName;
    private Integer shopItemId;
    private String shopItemName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;

}
