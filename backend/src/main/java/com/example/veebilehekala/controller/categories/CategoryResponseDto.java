package com.example.veebilehekala.controller.categories;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class CategoryResponseDto {
    private Integer id;
    private String name;
}
