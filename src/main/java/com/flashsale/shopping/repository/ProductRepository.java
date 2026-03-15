package com.flashsale.shopping.repository;

import com.flashsale.shopping.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

    @Query("""
        SELECT p FROM products p
        WHERE p.flashSaleStart <= CURRENT_TIMESTAMP
          AND p.flashSaleEnd >= CURRENT_TIMESTAMP
    """)
    List<ProductEntity> findActiveFlashSaleProducts();
}
