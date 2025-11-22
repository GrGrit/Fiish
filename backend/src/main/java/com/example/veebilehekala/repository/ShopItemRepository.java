package com.example.veebilehekala.repository;

import com.example.veebilehekala.entity.ShopItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShopItemRepository extends JpaRepository<ShopItem, Integer> {
}
