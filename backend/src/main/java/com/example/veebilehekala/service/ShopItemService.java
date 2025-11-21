package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.shopItem.ShopItemDto;
import com.example.veebilehekala.controller.shopItem.ShopItemResponseDto;
import com.example.veebilehekala.mapper.ShopItemMapper;
import com.example.veebilehekala.repository.ShopItem;
import com.example.veebilehekala.repository.ShopItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopItemService {
    private final ShopItemMapper shopItemMapper;
    private final ShopItemRepository shopItemRepository;


    public ShopItemResponseDto getShopItemById(Integer id) {
        ShopItem shopitem = shopItemRepository.findById(id).get();
        return shopItemMapper.mapToDto(shopitem);
    }

    public List<ShopItemResponseDto> getAllShopItems(Double min, Double max) {
        List<ShopItemResponseDto> items = shopItemRepository.findAll().stream()
                .map(shopItemGet -> new ShopItemResponseDto(shopItemGet.getId()
                        , shopItemGet.getName()
                        , shopItemGet.getDescription()
                        , shopItemGet.getPrice()
                , shopItemGet.getCategory_id(),
                        shopItemGet.getCategoryName()))
                .toList();

        if (min == null && max == null) {
            return items; // no filter → return all
        }

        if (min == null) min = 0.0;
        if (max == null) max = Double.MAX_VALUE;


        double minFinal = min;
        double maxFinal = max;

        return items.stream()
                .filter(item -> item.getPrice() >= minFinal && item.getPrice() <= maxFinal)
                .toList();
    }

    public void deleteShopItem(Integer id) {
        if (!shopItemRepository.existsById(id)) {
            throw new IllegalArgumentException("Item with id " + id + " does not exist");
        }
        shopItemRepository.deleteById(id);
    }

    public ShopItemResponseDto createShopItem(ShopItemDto shopItemDto) {
        ShopItem shopItem = new ShopItem();
        shopItem.setName(shopItemDto.getName());
        shopItem.setDescription(shopItemDto.getDescription());
        shopItem.setPrice(shopItemDto.getPrice());
        shopItem.setCategory_id(shopItemDto.getCategory_id());
        shopItem.setCategoryName(shopItemDto.getCategoryName());
        ShopItem savedShopItem = shopItemRepository.save(shopItem);

        return new ShopItemResponseDto(savedShopItem.getId(),
                savedShopItem.getName(),
                savedShopItem.getDescription(),
                savedShopItem.getPrice(),
                savedShopItem.getCategory_id(),
                savedShopItem.getCategoryName());
    }
}
