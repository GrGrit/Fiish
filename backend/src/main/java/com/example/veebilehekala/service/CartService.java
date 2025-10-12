package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.cartItem.AddToCartDto;
import com.example.veebilehekala.controller.cartItem.CartItemResponseDto;
import com.example.veebilehekala.controller.shopItem.ShopItemResponseDto;
import com.example.veebilehekala.mapper.CartItemMapper;
import com.example.veebilehekala.repository.CartItem;
import com.example.veebilehekala.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ShopItemService shopItemService;
    private final CartItemMapper cartItemMapper;

    @Transactional
    public CartItemResponseDto addToCart(AddToCartDto dto) {
        ShopItemResponseDto shopItem = shopItemService.getShopItemById(dto.getShopItemId());

        Optional<CartItem> existingItem = cartItemRepository
                .findByUserIdAndShopItemId(dto.getUserId(), dto.getShopItemId());

        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + dto.getQuantity());
            CartItem updated = cartItemRepository.save(cartItem);
            return cartItemMapper.toResponseDto(updated);
        } else {
            CartItem cartItem = cartItemMapper.fromShopItem(shopItem, dto.getUserId(), dto.getQuantity());
            CartItem saved = cartItemRepository.save(cartItem);
            return cartItemMapper.toResponseDto(saved);
        }
    }

    public List<CartItemResponseDto> getCartByUserId(Long userId) {
        return cartItemRepository.findByUserId(userId)
                .stream()
                .map(cartItemMapper::toResponseDto)
                .toList();
    }

    public CartItemResponseDto getCartItemById(Integer id) {
        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found with id: " + id));
        return cartItemMapper.toResponseDto(item);
    }

    public void deleteCartItem(Integer id) {
        if (!cartItemRepository.existsById(id)) {
            throw new IllegalArgumentException("Cart item with id " + id + " does not exist");
        }
        cartItemRepository.deleteById(id);
    }

    @Transactional
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
