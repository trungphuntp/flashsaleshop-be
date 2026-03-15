package com.flashsale.shopping.service.Imp;

import com.flashsale.shopping.dto.OrderDTO;
import com.flashsale.shopping.entity.OrderEntity;
import com.flashsale.shopping.mapper.OrderMapper;
import com.flashsale.shopping.repository.OrderRepository;
import com.flashsale.shopping.request.FlashSaleOrderRequest;
import com.flashsale.shopping.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImp implements OrderService {


    private final OrderMapper orderMapper;
    private final RedisTemplate<String, String> redisTemplate;
    private final OrderRepository orderRepository;


    @Override
    public OrderDTO createOrder(FlashSaleOrderRequest flashSaleOrderRequest) {
        String priceKey = "flashsale:price:" + flashSaleOrderRequest.getProductId();
        String priceStr = redisTemplate.opsForValue().get(priceKey);
        if (priceStr == null) {
            throw new IllegalStateException("Không tìm thấy giá!");
        }
        double price = Double.parseDouble(priceStr);
        OrderEntity orderEntity = orderMapper.flashSaleOrderToOrderEntity(flashSaleOrderRequest, price);
        OrderEntity saveOrder = orderRepository.save(orderEntity);
        return orderMapper.OrderEntityToOrderDTOForFlashSale(saveOrder, flashSaleOrderRequest.getUserId(),flashSaleOrderRequest.getProductId());
    }
}
