package com.example.veebilehekala.repository;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cart_items")
@Data
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    // Will use ShopItem object in the future along with user object
    private Integer shopItemId;
    private Long userId;
    private String name;
    private String description;
    private Float price;
    private Integer quantity;
}
