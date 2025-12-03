package com.example.veebilehekala.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    private float totalPrice;
    @ManyToOne
    @JoinColumn(name = "coupon_id")
    private Coupon coupon;
    private LocalDateTime createdAt;


}
