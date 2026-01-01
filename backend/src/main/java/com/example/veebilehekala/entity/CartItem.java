package com.example.veebilehekala.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cart_items")
@Data
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne
    @JoinColumn(name = "shop_item_id")
    private ShopItem shopItem;
    private Long userId;
    private Integer quantity;
}
