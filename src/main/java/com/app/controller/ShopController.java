package com.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.app.dto.ShopRequest;
import com.app.entity.Shop;
import com.app.entity.ShopCategory;
import com.app.service.ShopService;

import java.util.List;

@RestController
@RequestMapping("/shops")
@RequiredArgsConstructor
public class ShopController {

    private final ShopService shopService;

    @PostMapping
    public Shop createShop(
            @RequestBody ShopRequest request
    ) {

        return shopService.createShop(request);
    }

    @GetMapping
    public List<Shop> getAllShops() {

        return shopService.getAllShops();
    }

    @GetMapping("/category/{category}")
    public List<Shop> getByCategory(
            @PathVariable ShopCategory category
    ) {

        return shopService.getShopsByCategory(category);
    }

    @GetMapping("/nearby")
    public List<Shop> nearbyShops(

            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam double radius

    ) {

        return shopService.getNearbyShops(
                latitude,
                longitude,
                radius
        );
    }
}