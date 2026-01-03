package com.example.veebilehekala.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.example.veebilehekala.repository.CouponRepository;
import com.example.veebilehekala.entity.Coupon;
import com.example.veebilehekala.controller.coupon.CouponResponseDto;
import com.example.veebilehekala.exception.ApplicationException;
import com.example.veebilehekala.controller.coupon.CouponAddDto;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CouponService {
    private final CouponRepository couponRepository;


    public CouponResponseDto getCouponByCode(String code) {
        Coupon coupon = couponRepository.findByCode(code)
                .orElseThrow(() -> new ApplicationException("Coupon not found", 404));
        return CouponResponseDto.builder()
                .code(coupon.getCode())
                .discount(coupon.getDiscount())
                .success(true)
                .build();
    }

    public CouponResponseDto addCoupon(CouponAddDto couponAddDto) {
        Optional<Coupon> coupon = couponRepository.findByCode(couponAddDto.getCode());
        if (coupon.isPresent()) {
            throw new ApplicationException("Coupon already exists", 409);
        }
        Coupon newCoupon = new Coupon();
        newCoupon.setCode(couponAddDto.getCode());
        newCoupon.setDiscount(couponAddDto.getDiscount());
        couponRepository.save(newCoupon);
        log.info("Coupon added: {}", newCoupon.getCode());
        return CouponResponseDto.builder()
                .code(newCoupon.getCode())
                .discount(newCoupon.getDiscount())
                .success(true)
                .build();
    }
}
