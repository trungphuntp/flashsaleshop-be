package com.flashsale.shopping.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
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
}
