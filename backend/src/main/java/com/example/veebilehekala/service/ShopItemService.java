package com.example.veebilehekala.service;

import java.util.List;
import com.example.veebilehekala.repository.ShopItemSpecifications;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Sort;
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
        ShopItem shopItem = shopItemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShopItem not found with id " + id
                ));
        return shopItemMapper.mapToDto(shopItem);
    }

    public List<ShopItemResponseDto> getAllShopItems(
            Double min,
            Double max,
            List<Integer> categoryIds,
            String sort
    ) {
        Sort sortSpec = switch (sort == null ? "" : sort) {
            case "name_asc"  -> Sort.by("name").ascending();
            case "name_desc" -> Sort.by("name").descending();
            case "price_desc"-> Sort.by("price").descending();
            default          -> Sort.by("price").ascending();
        };

        return shopItemRepository
                .findAll(
                        ShopItemSpecifications.withFilters(min, max, categoryIds),
                        sortSpec
                )
                .stream()
                .map(i -> new ShopItemResponseDto(
                        i.getId(),
                        i.getName(),
                        i.getDescription(),
                        i.getPrice(),
                        i.getCategory().getId(),
                        i.getCategory().getName()
                ))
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
