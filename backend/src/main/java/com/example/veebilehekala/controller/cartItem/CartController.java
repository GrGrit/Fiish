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

    @GetMapping("items/{itemId}")
    public ItemResponseDto getItem(@PathVariable Integer itemId){
        return cartService.getItem(itemId);
    }

    @GetMapping("items")
    public List<ItemResponseDto> getItems() {
        return cartService.getAllItems();
    }

    @DeleteMapping("items/{itemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Integer itemId){
        cartService.deleteItem(itemId);
    }

    @PostMapping("items")
    @ResponseStatus(HttpStatus.CREATED)
    public ItemResponseDto addItem(@RequestBody ItemDto item) {
        return cartService.createItem(item);
    }
}
