package com.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.app.dto.ProductRequest;
import com.app.entity.Product;
import com.app.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product createProduct(
            @RequestBody ProductRequest request
    ) {

        return productService.createProduct(request);
    }

    @GetMapping
    public List<Product> getAllProducts() {

        return productService.getAllProducts();
    }

    @GetMapping("/shop/{shopId}")
    public List<Product> getProductsByShop(
            @PathVariable Long shopId
    ) {

        return productService.getProductsByShop(shopId);
    }
}