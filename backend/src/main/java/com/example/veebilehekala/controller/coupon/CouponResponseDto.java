package com.example.veebilehekala.controller.coupon;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class CouponResponseDto {
    @Schema(description = "Success", example = "true")
    private boolean success;

}
