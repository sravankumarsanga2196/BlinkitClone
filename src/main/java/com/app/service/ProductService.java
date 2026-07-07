package com.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.app.dto.ProductRequest;
import com.app.entity.Product;
import com.app.entity.Shop;
import com.app.repository.ProductRepository;
import com.app.repository.ShopRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;

    public Product createProduct(
            ProductRequest request
    ) {

        Shop shop = shopRepository.findById(
                request.getShopId()
        ).orElseThrow();

        Product product = Product.builder()
                .productName(request.getProductName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .imageUrl(request.getImageUrl())
                .category(request.getCategory())
                .available(true)
                .shop(shop)
                .build();

        return productRepository.save(product);
    }

    public List<Product> getProductsByShop(
            Long shopId
    ) {

        return productRepository.findByShopId(shopId);
    }

    public List<Product> getAllProducts() {

        return productRepository.findByAvailableTrue();
    }
}