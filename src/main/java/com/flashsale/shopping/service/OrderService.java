package com.flashsale.shopping.service;

import com.flashsale.shopping.dto.OrderDTO;
import com.flashsale.shopping.request.FlashSaleOrderRequest;

public interface OrderService {
    OrderDTO createOrder(FlashSaleOrderRequest flashSaleOrderRequest);
}
