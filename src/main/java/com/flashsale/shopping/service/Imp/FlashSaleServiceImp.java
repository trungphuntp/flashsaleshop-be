package com.flashsale.shopping.service.Imp;

import com.flashsale.shopping.redis.FlashSaleLuaScript;
import com.flashsale.shopping.request.FlashSaleOrderRequest;
import com.flashsale.shopping.service.FlashSaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlashSaleServiceImp implements FlashSaleService {

    private final RedisTemplate<String, String> redisTemplate;
    private final FlashSaleLuaScript flashSaleLuaScript;

    @Override
    public long placeOrder(FlashSaleOrderRequest flashSaleOrderRequest) {
        String stockKey = "flashsale:stock:" + flashSaleOrderRequest.getProductId();
        String userKey = "flashsale:user:" + flashSaleOrderRequest.getProductId() + ":" + flashSaleOrderRequest.getUserId();

//        lua script
        Long result = redisTemplate.execute(
                flashSaleLuaScript.flashSaleScript(),
                List.of(stockKey, userKey),
                flashSaleOrderRequest.getQuantity().toString(),
                "2"
        );

        if (result == 0) {
            throw new RuntimeException("Đã có lỗi xảy ra vui lòng thử lại!");
        }
        return result;
    }
}
