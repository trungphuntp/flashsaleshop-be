package com.flashsale.shopping.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlashSaleOrderRequest {
    @NotNull(message = "productId không được null")
    private Integer productId;
    @NotNull(message = "userId không được null")
    @NotEmpty(message = "userId không được để trống")
    private String userId;

    @NotNull(message = "quantity không được null")
    private Integer quantity;
}
