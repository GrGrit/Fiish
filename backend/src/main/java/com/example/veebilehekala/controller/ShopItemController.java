package com.example.veebilehekala.controller;

import com.example.veebilehekala.service.ShopItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class ShopItemController {

    private final ShopItemService shopItemService;

    @GetMapping("shop/{id}")
    public ShopItemResponseDto getShopItemById(@PathVariable Integer id) {
        return shopItemService.getShopItemById(id);
    }

    @GetMapping("shop")
    public List<ShopItemResponseDto> getAllShopItems() {
        return shopItemService.getAllShopItems();
    }

}
