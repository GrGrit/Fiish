package com.example.veebilehekala.controller.coupon;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.veebilehekala.service.CouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
@Tag(name = "Coupons", description = "Coupons API")
public class CouponController {

    private final CouponService couponService;

    @PostMapping("admin/coupons/add")
    @Operation(summary = "Add coupon", description = "Add a new coupon")
    @ApiResponse(responseCode = "200", description = "Coupon added successfully")
    public ResponseEntity<CouponResponseDto> applyCoupon(@RequestBody CouponAddDto couponAddDto) {
        return ResponseEntity.ok(couponService.addCoupon(couponAddDto));
    }

    @GetMapping("public/coupons/{code}")
    @Operation(summary = "Get coupon by code", description = "Get coupon by code")
    @ApiResponse(responseCode = "200", description = "Found and return coupon")
    public ResponseEntity<CouponResponseDto> getCouponByCode(@PathVariable String code) {
        return ResponseEntity.ok(couponService.getCouponByCode(code));
    }
}
