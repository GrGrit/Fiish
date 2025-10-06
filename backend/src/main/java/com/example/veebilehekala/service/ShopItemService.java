package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.EmployeeResponseDto;
import com.example.veebilehekala.controller.ShopItemDto;
import com.example.veebilehekala.controller.ShopItemResponseDto;
import com.example.veebilehekala.controller.UserDto;
import com.example.veebilehekala.mapper.ShopItemMapper;
import com.example.veebilehekala.repository.Employee;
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

    public List<ShopItemResponseDto> getAllShopItems() {
        return shopItemRepository.findAll().stream()
                .map(shopItemGet -> new ShopItemResponseDto(shopItemGet.getId()
                        , shopItemGet.getName()
                        , shopItemGet.getDescription()
                        , shopItemGet.getPrice()))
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
        ShopItem savedShopItem = shopItemRepository.save(shopItem);

        return new ShopItemResponseDto(savedShopItem.getId(),
                savedShopItem.getName(),
                savedShopItem.getDescription(),
                savedShopItem.getPrice());
    }
}
