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
public class OrderDTO {
    private int id;
    private String orderCode;
    private int quantity;
    private double price;
    private String status;
    private String userId;
    private int productId;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
