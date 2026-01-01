package com.example.veebilehekala.controller.coupon;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class CouponResponseDto {
    @Schema(description = "Success", example = "true")
    private boolean success;

}
