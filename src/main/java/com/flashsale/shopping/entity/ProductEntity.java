package com.flashsale.shopping.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String description;

    private double originalPrice;

    private double salePrice;

    private int stock;

    private int maxPerUser;

    private LocalDateTime flashSaleStart;
    private LocalDateTime flashSaleEnd;

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    @OneToMany(mappedBy = "product")
    private List<OrderEntity> listOrders;
}
