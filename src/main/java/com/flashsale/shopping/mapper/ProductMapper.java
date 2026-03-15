package com.flashsale.shopping.mapper;

import com.flashsale.shopping.dto.ProductDTO;
import com.flashsale.shopping.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDTO ProductEntityToProductDTO(ProductEntity productEntity) {
        return ProductDTO.builder()
                .id(productEntity.getId())
                .name(productEntity.getName())
                .description(productEntity.getDescription())
                .originalPrice(productEntity.getOriginalPrice())
                .salePrice(productEntity.getSalePrice())
                .stock(productEntity.getStock())
                .maxPerUser(productEntity.getMaxPerUser())
                .flashSaleStart(productEntity.getFlashSaleStart())
                .flashSaleEnd(productEntity.getFlashSaleEnd())
                .createdDate(productEntity.getCreatedDate())
                .updatedDate(productEntity.getUpdatedDate())
                .build();
    }
}
