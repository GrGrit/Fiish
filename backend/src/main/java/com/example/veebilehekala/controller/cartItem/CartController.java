package com.example.veebilehekala.controller.cartItem;

import com.example.veebilehekala.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class CartController {

    private final CartService cartService;
    private static final Long HARDCODED_USER_ID = 1L;

    // Easy solution (because user id is hardcoded)
    @GetMapping("/cart")
    public List<CartItemResponseDto> getCart() {
        return cartService.getCartByUserId(HARDCODED_USER_ID);
    }

    // Easy solution (because user id is hardcoded)
    @PostMapping("/cart/add/{shopItemId}")
    @ResponseStatus(HttpStatus.CREATED)
    public CartItemResponseDto addToCartSimple(@PathVariable Integer shopItemId) {
        AddToCartDto dto = new AddToCartDto();
        dto.setShopItemId(shopItemId);
        dto.setUserId(HARDCODED_USER_ID);
        dto.setQuantity(1);
        return cartService.addToCart(dto);
    }

    @PostMapping("/cart")
    @ResponseStatus(HttpStatus.CREATED)
    public CartItemResponseDto addToCart(@RequestBody AddToCartDto dto) {
        return cartService.addToCart(dto);
    }

    @GetMapping("/user/{userId}")
    public List<CartItemResponseDto> getUserCart(@PathVariable Long userId) {
        return cartService.getCartByUserId(userId);
    }

    @GetMapping("/cart/{id}")
    public CartItemResponseDto getCartItemById(@PathVariable Integer id) {
        return cartService.getCartItemById(id);
    }

    @DeleteMapping("/cart/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCartItem(@PathVariable Integer id) {
        cartService.deleteCartItem(id);
    }

    @DeleteMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
    }
}
