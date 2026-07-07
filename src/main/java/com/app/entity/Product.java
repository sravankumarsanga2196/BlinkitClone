package com.app.entity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private String imageUrl;
    private String category;
    private boolean available;

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;
}