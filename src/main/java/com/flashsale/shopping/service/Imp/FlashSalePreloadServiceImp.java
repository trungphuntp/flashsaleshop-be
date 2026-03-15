package com.flashsale.shopping.service.Imp;

import com.flashsale.shopping.entity.ProductEntity;
import com.flashsale.shopping.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlashSalePreloadServiceImp{

    private final ProductRepository productRepository;
    @Qualifier("redisTemplateDb0")
    private final RedisTemplate<String, String> redisTemplateDb00;

    @PostConstruct
    public void preloadFlashSaleData() {
        List<ProductEntity> products =
                productRepository.findActiveFlashSaleProducts();

        for (ProductEntity product : products) {
            System.out.println(product.getId());

            String stockKey = "flashsale:stock:" + product.getId();
            String maxKey   = "flashsale:max:" + product.getId();
            String priceKey = "flashsale:price:" + product.getId();

            redisTemplateDb00.opsForValue()
                    .set(stockKey, String.valueOf(product.getStock()));

            redisTemplateDb00.opsForValue()
                    .set(maxKey, String.valueOf(product.getMaxPerUser()));

            redisTemplateDb00.opsForValue()
                    .set(priceKey, String.valueOf(product.getSalePrice()));
        }
    }
}
