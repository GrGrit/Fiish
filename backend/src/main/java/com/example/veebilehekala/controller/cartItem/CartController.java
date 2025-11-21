package com.example.veebilehekala.controller.cartItem;

import com.example.veebilehekala.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/")
public class CartController {

    private final CartService cartService;

    @GetMapping("cart")
    public List<CartItemResponseDto> getCart(Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        return cartService.getCartByUserId(userId);
    }

    @PostMapping("cart")
    @ResponseStatus(HttpStatus.CREATED)
    public CartItemResponseDto addToCart(@RequestBody AddToCartDto dto, Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        return cartService.addToCart(userId,dto);
    }

    @DeleteMapping("cart/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCartItem(@PathVariable Integer id, Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        cartService.deleteCartItem(userId, id);
    }

    @DeleteMapping("cart")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clearCart(Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        cartService.clearCart(userId);
    }
}
