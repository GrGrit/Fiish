package com.example.veebilehekala.controller.coupon;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class CouponDto {
    @NotBlank(message = "Code is required")
    @Schema(description = "Coupon code", example = "123456")
    private String code;
}
