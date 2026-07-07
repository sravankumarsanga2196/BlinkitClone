package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Shop;
import com.app.entity.ShopCategory;

import java.util.List;

public interface ShopRepository extends JpaRepository<Shop, Long> {

    List<Shop> findByCategory(ShopCategory category);

    List<Shop> findByActiveTrue();
}