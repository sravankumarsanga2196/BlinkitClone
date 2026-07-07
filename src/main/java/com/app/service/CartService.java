package com.app.service;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dto.AddCartRequest;

import com.app.entity.Cart;
import com.app.entity.CartItem;
import com.app.entity.Product;
import com.app.entity.User;
import com.app.repository.CartItemRepository;
import com.app.repository.CartRepository;
import com.app.repository.ProductRepository;
import com.app.repository.UserRepository;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;

    private final CartItemRepository cartItemRepository;

    private final ProductRepository productRepository;
        private final UserRepository userRepository;

        @Transactional
        public Cart addToCart(AddCartRequest request) {

            // GET LOGGED-IN USER EMAIL
            String email = SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

            // FIND USER
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

            // FIND USER CART
            Cart cart = cartRepository.findByUser(user)
                    .orElse(null);

            // CREATE CART IF NOT EXISTS
            if (cart == null) {

                cart = new Cart();

                cart.setUser(user);

                cart.setItems(new ArrayList<>());

                cart = cartRepository.save(cart);
            }

            // FIND PRODUCT
            Product product = productRepository.findById(
                    request.getProductId()
            ).orElseThrow(() ->
                    new RuntimeException("Product not found")
            );

            // CHECK EXISTING PRODUCT IN CART
            CartItem existingItem = cart.getItems()
                    .stream()
                    .filter(item ->
                            item.getProduct().getId()
                                    .equals(product.getId()))
                    .findFirst()
                    .orElse(null);

            // IF PRODUCT ALREADY EXISTS
            if (existingItem != null) {

                existingItem.setQuantity(
                        existingItem.getQuantity()
                                + request.getQuantity()
                );

                cartItemRepository.save(existingItem);

            } else {

                // CREATE NEW ITEM
                CartItem item = CartItem.builder()
                        .cart(cart)
                        .product(product)
                        .quantity(request.getQuantity())
                        .build();

                cartItemRepository.save(item);

                cart.getItems().add(item);
            }

            return cartRepository.save(cart);
        }
    
    @Transactional
    public String removeCartItem(Long cartItemId) {

        CartItem item = cartItemRepository.findById(
                cartItemId
        ).orElseThrow(() ->
                new RuntimeException(
                        "Cart item not found"
                )
        );

        cartItemRepository.delete(item);

        return "Item removed from cart";
    }

    @Transactional
    public Cart updateQuantity(
            Long cartItemId,
            Integer quantity
    ) {

        CartItem item = cartItemRepository.findById(
                cartItemId
        ).orElseThrow(() ->
                new RuntimeException(
                        "Cart item not found"
                )
        );

        item.setQuantity(quantity);

        cartItemRepository.save(item);

        return item.getCart();
    }
}