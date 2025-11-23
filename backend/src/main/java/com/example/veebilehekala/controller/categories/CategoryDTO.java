package com.example.veebilehekala.controller.categories;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class CategoryDTO {
    @NotBlank(message = "Name is required")
    @Schema(description = "Category name", example = "Books")
    private String name;
}