package com.flashsale.shopping.mapper;

import com.flashsale.shopping.dto.OrderDTO;
import com.flashsale.shopping.entity.OrderEntity;
import com.flashsale.shopping.entity.ProductEntity;
import com.flashsale.shopping.entity.UserEntity;
import com.flashsale.shopping.request.FlashSaleOrderRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class OrderMapper {
    public OrderDTO OrderEntityToOrderDTOForFlashSale(OrderEntity orderEntity, String userId, int productId) {
        return OrderDTO.builder()
                .id(orderEntity.getId())
                .orderCode(orderEntity.getOrderCode())
                .price(orderEntity.getPrice())
                .quantity(orderEntity.getQuantity())
                .status(orderEntity.getStatus())
                .userId(orderEntity.getUser().getId())
                .userId(userId)
                .productId(productId)
                .createdDate(orderEntity.getCreatedDate())
                .updatedDate(orderEntity.getUpdatedDate())
                .build();
    }


    public OrderEntity flashSaleOrderToOrderEntity(FlashSaleOrderRequest flashSaleOrderRequest, double priceProduct) {
        return OrderEntity.builder()
                .orderCode(flashSaleOrderRequest.getUserId() + "_"+ flashSaleOrderRequest.getProductId() + LocalDateTime.now().toString())
                .quantity(flashSaleOrderRequest.getQuantity())
                .price(priceProduct * flashSaleOrderRequest.getQuantity())
                .status("SUCCESS")
                .product(ProductEntity.builder().id(flashSaleOrderRequest.getProductId()).build())
                .user(UserEntity.builder().id(flashSaleOrderRequest.getUserId()).build())
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();
    }
}
