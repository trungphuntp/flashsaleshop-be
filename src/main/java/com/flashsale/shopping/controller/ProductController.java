package com.flashsale.shopping.controller;

import com.flashsale.shopping.response.BaseResponse;
import com.flashsale.shopping.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/product")
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/flash-sale")
    public ResponseEntity<?> getProductFlashSale(){
        return ResponseEntity.ok(BaseResponse.success(productService.getProductFlashSale(),"Đặt hàng thành công!"));
    }
}
