package com.flashsale.shopping.constant;
public final class SecurityConstants {
    private SecurityConstants() {
        // Utility class - không cho phép khởi tạo
    }

    public static final String[] API_PUBLIC_URLS = {
            "/api/product/flash-sale/**",
            "/api/flash-sale/order"
    };
}
