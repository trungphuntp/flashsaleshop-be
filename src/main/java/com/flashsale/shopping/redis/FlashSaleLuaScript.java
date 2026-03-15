package com.flashsale.shopping.redis;

import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

@Component
public class FlashSaleLuaScript {

    @Bean
    public DefaultRedisScript<Long> flashSaleScript() {
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setResultType(Long.class);
        script.setLocation(new ClassPathResource("/redis/flash-sale.lua"));
        return script;
    }
}
