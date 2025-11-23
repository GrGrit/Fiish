package com.example.veebilehekala.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.veebilehekala.controller.shopitem.ShopItemDto;
import com.example.veebilehekala.controller.shopitem.ShopItemResponseDto;
import com.example.veebilehekala.entity.Category;
import com.example.veebilehekala.entity.ShopItem;
import com.example.veebilehekala.mapper.ShopItemMapper;
import com.example.veebilehekala.repository.CategoryRepository;
import com.example.veebilehekala.repository.ShopItemRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ShopItemService {
    private final ShopItemMapper shopItemMapper;
    private final ShopItemRepository shopItemRepository;
    private final CategoryRepository categoryRepository;

    public ShopItemResponseDto getShopItemById(Integer id) {
        ShopItem shopitem = shopItemRepository.findById(id).get();
        return shopItemMapper.mapToDto(shopitem);
    }

    public List<ShopItemResponseDto> getAllShopItems(Double min, Double max,List<Integer> categoryIds, String sort) {
        List<ShopItemResponseDto> items = shopItemRepository.findAll().stream()
                .map(shopItemGet -> new ShopItemResponseDto(shopItemGet.getId(), shopItemGet.getName(),
                        shopItemGet.getDescription(), shopItemGet.getPrice(), shopItemGet.getCategory().getId(),
                        shopItemGet.getCategory().getName()))
                .toList();

        // PRICE FILTER
        double minFinal = (min != null) ? min : 0.0;
        double maxFinal = (max != null) ? max : Double.MAX_VALUE;

        List<ShopItemResponseDto> filtered = items.stream()
                .filter(item -> item.getPrice() >= minFinal && item.getPrice() <= maxFinal)
                .toList();

        // CATEGORY FILTER
        if (categoryIds != null && !categoryIds.isEmpty()) {
            filtered = filtered.stream()
                    .filter(i -> categoryIds.contains(i.getCategoryId()))
                    .toList();
        }

        // SORTING
        Comparator<ShopItemResponseDto> comparator = switch (sort) {
            case "name_asc" -> Comparator.comparing(ShopItemResponseDto::getName);
            case "name_desc" -> Comparator.comparing(ShopItemResponseDto::getName).reversed();
            case "price_desc" -> Comparator.comparing(ShopItemResponseDto::getPrice).reversed();
            default -> Comparator.comparing(ShopItemResponseDto::getPrice); // Price ascending
        };

        // Sort the list
        return filtered.stream()
                .sorted(comparator)
                .toList();
    }

    public void deleteShopItem(Integer id) {
        if (!shopItemRepository.existsById(id)) {
            throw new IllegalArgumentException("Item with id " + id + " does not exist");
        }
        shopItemRepository.deleteById(id);
        log.info("Shop item deleted: {}", id);
    }

    public ShopItemResponseDto createShopItem(ShopItemDto shopItemDto) {
        Category category = categoryRepository.findById(shopItemDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + shopItemDto.getCategoryId()));

        ShopItem shopItem = new ShopItem();
        shopItem.setName(shopItemDto.getName());
        shopItem.setDescription(shopItemDto.getDescription());
        shopItem.setPrice(shopItemDto.getPrice());
        shopItem.setCategory(category);

        ShopItem savedShopItem = shopItemRepository.save(shopItem);
        log.info("Shop item created: {}", savedShopItem.getId());

        return new ShopItemResponseDto(savedShopItem.getId(),
                savedShopItem.getName(),
                savedShopItem.getDescription(),
                savedShopItem.getPrice(),
                savedShopItem.getCategory().getId(),
                savedShopItem.getCategory().getName());
    }
}
