package com.example.veebilehekala.controller.review;

import lombok.Data;

@Data

public class ReviewDto {
    private String customerName;
    private Integer shopItemId;
    private Integer rating;
    private String comment;
}
