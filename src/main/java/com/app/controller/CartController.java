package com.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.app.dto.AddCartRequest;
import com.app.entity.Cart;
import com.app.service.CartService;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Cart addToCart(
            @RequestBody AddCartRequest request
    ) {

        return cartService.addToCart(request);
    }

    @DeleteMapping("/remove/{cartItemId}")
    public String removeItem(
            @PathVariable Long cartItemId
    ) {

        return cartService.removeCartItem(cartItemId);
    }

    @PutMapping("/update")
    public Cart updateQuantity(

            @RequestParam Long cartItemId,
            @RequestParam Integer quantity

    ) {

        return cartService.updateQuantity(
                cartItemId,
                quantity
        );
    }
}