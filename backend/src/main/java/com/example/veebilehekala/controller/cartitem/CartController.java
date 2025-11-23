package com.example.veebilehekala.controller.cartitem;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.veebilehekala.service.CartService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/")
@Tag(name = "Cart", description = "Cart API")
public class CartController {

    private final CartService cartService;

    @Operation(summary = "Get cart", description = "Get cart by user id")
    @ApiResponse(responseCode = "200", description = "Found and return cart items")
    @GetMapping("cart")
    public ResponseEntity<Object> getCart(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Please log in");
        }
        Long userId = cartService.getUserIdFromAuth(auth);
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }

    @PostMapping("cart")
    @Operation(summary = "Add to cart", description = "Add item to cart")
    @ApiResponse(responseCode = "201", description = "Item added to cart")
    @ResponseStatus(HttpStatus.CREATED)
    public CartItemResponseDto addToCart(@RequestBody AddToCartDto dto, Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        return cartService.addToCart(userId, dto);
    }

    @DeleteMapping("cart/{id}")
    @Operation(summary = "Delete cart item", description = "Delete item from cart")
    @ApiResponse(responseCode = "204", description = "Item deleted from cart")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCartItem(@PathVariable Integer id, Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        cartService.deleteCartItem(userId, id);
    }

    @DeleteMapping("cart")
    @Operation(summary = "Clear cart", description = "Clear all items from cart")
    @ApiResponse(responseCode = "204", description = "Cart cleared")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clearCart(Authentication auth) {
        Long userId = cartService.getUserIdFromAuth(auth);
        cartService.clearCart(userId);
    }
}
