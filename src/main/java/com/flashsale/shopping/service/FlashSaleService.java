package com.flashsale.shopping.service;

import com.flashsale.shopping.request.FlashSaleOrderRequest;
import org.springframework.web.bind.annotation.RequestBody;

public interface FlashSaleService {
    long placeOrder(@RequestBody FlashSaleOrderRequest flashSaleOrderRequest);
}
