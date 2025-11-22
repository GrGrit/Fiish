package com.example.veebilehekala.controller.shopItem;

import com.example.veebilehekala.service.ShopItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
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

    @GetMapping("/shop")
    public List<ShopItemResponseDto> getShopItems(
            @RequestParam(name = "minPrice", required = false) Double minPrice,
            @RequestParam(name = "maxPrice", required = false) Double maxPrice
    ) {
        return shopItemService.getAllShopItems(minPrice, maxPrice);
    }

    @PostMapping("admin")
    @ResponseStatus(HttpStatus.CREATED)
    public ShopItemResponseDto createShopItem(@RequestBody ShopItemDto shopItemDto) {
        return shopItemService.createShopItem(shopItemDto);
    }

    @DeleteMapping("admin/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Integer id) {
        shopItemService.deleteShopItem(id);
    }

}
