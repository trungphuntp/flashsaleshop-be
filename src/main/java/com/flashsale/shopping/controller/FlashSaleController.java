package com.flashsale.shopping.controller;

import com.flashsale.shopping.request.FlashSaleOrderRequest;
import com.flashsale.shopping.response.BaseResponse;
import com.flashsale.shopping.service.FlashSaleService;
import com.flashsale.shopping.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/flash-sale")
@RequiredArgsConstructor
public class FlashSaleController {


    private final FlashSaleService flashSaleService;
    private final OrderService orderService;
    @PostMapping("/order")
    public ResponseEntity<?> order(@RequestBody FlashSaleOrderRequest flashSaleOrderRequest) {
        long result = flashSaleService.placeOrder(flashSaleOrderRequest);
        if (result == -1) {
            return ResponseEntity.ok(BaseResponse.error("Hết hàng!", HttpStatus.valueOf(409)));
        }
        if (result == -2) {
            return ResponseEntity.ok(BaseResponse.error("Bạn đã mua tối đa số lượng mua cho sản phẩm này!", HttpStatus.valueOf(410)));
        }
        if (result == -3) {
            return ResponseEntity.ok(BaseResponse.error("Sản phẩm không còn tồn tại!", HttpStatus.valueOf(404)));
        }
//        Tạo order
        orderService.createOrder(flashSaleOrderRequest);
        return ResponseEntity.ok(BaseResponse.success("","Đặt hàng thành công!"));
    }
}
