package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.coupon.CouponAddDto;
import com.example.veebilehekala.controller.coupon.CouponResponseDto;
import com.example.veebilehekala.entity.Coupon;
import com.example.veebilehekala.exception.ApplicationException;
import com.example.veebilehekala.repository.CouponRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CouponService couponService;

    private CouponResponseDto couponResponseDto;
    private String code;
    private Coupon coupon;
    private CouponAddDto couponAddDto;

    @BeforeEach
    void setUp() {
        couponResponseDto = new CouponResponseDto(true);
        code = "123456";
        coupon = Coupon.builder().id(1).code("123456").discount(10.0f).build();
        couponAddDto = CouponAddDto.builder().code("123456").discount(0.1f).build();
    }

    @Test
    void testGetCouponByCodeWorks() {
        given(couponRepository.findByCode(code))
                .willReturn(Optional.of(coupon));

        CouponResponseDto response = couponService.getCouponByCode(code);

        assertEquals(couponResponseDto, response);
    }

    @Test
    void testAddCouponExists() {
        given(couponRepository.findByCode(code)).willReturn(Optional.of(coupon));

        assertThrows(ApplicationException.class, () -> {
            couponService.addCoupon(couponAddDto);
        });
    }

    @Test
    void testAddCouponSuccessWorks() {
        given(couponRepository.findByCode(code)).willReturn(Optional.empty());

        CouponResponseDto response = couponService.addCoupon(couponAddDto);

        assertEquals(couponResponseDto, response);
    }
}
