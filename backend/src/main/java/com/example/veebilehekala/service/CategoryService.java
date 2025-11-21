package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.categories.CategoryDTO;
import com.example.veebilehekala.controller.categories.CategoryResponseDto;
import com.example.veebilehekala.controller.shopItem.ShopItemDto;
import com.example.veebilehekala.controller.shopItem.ShopItemResponseDto;
import com.example.veebilehekala.mapper.CategoryMapper;
import com.example.veebilehekala.repository.CartItem;
import com.example.veebilehekala.repository.Category;
import com.example.veebilehekala.repository.ShopItem;
import com.example.veebilehekala.repository.category.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryResponseDto
                        (category.getId(),
                                category.getName()))
                .toList();
    }

    public CategoryResponseDto getCategoryById(Integer id) {
        Category category = categoryRepository.findById(id).get();
        return categoryMapper.mapToDTO(category);
    }

    public CategoryResponseDto createCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());
        Category savedCategory = categoryRepository.save(category);

        return new CategoryResponseDto(savedCategory.getId(),
                savedCategory.getName());

    }

}
