package com.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.app.dto.ShopRequest;
import com.app.entity.Shop;
import com.app.entity.ShopCategory;
import com.app.repository.ShopRepository;
import com.app.util.DistanceUtil;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopService {

    private final ShopRepository shopRepository;

    public Shop createShop(ShopRequest request) {

        Shop shop = Shop.builder()
                .shopName(request.getShopName())
                .ownerName(request.getOwnerName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .category(request.getCategory())
                .active(true)
                .build();

        return shopRepository.save(shop);
    }

    public List<Shop> getAllShops() {

        return shopRepository.findByActiveTrue();
    }

    public List<Shop> getShopsByCategory(
            ShopCategory category
    ) {

        return shopRepository.findByCategory(category);
    }

    public List<Shop> getNearbyShops(
            double userLat,
            double userLon,
            double radiusKm
    ) {

        List<Shop> shops =
                shopRepository.findByActiveTrue();

        List<Shop> nearby = new ArrayList<>();

        for (Shop shop : shops) {

            double distance =
                    DistanceUtil.calculateDistance(
                            userLat,
                            userLon,
                            shop.getLatitude(),
                            shop.getLongitude()
                    );

            if(distance <= radiusKm) {
                nearby.add(shop);
            }
        }

        return nearby;
    }
}