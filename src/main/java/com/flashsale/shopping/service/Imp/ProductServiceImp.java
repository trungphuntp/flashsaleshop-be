package com.flashsale.shopping.service.Imp;

import com.flashsale.shopping.dto.ProductDTO;
import com.flashsale.shopping.mapper.ProductMapper;
import com.flashsale.shopping.repository.ProductRepository;
import com.flashsale.shopping.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductDTO> getProductFlashSale() {
        return productRepository.findActiveFlashSaleProducts().stream().map(p->productMapper.ProductEntityToProductDTO(p)).toList();
    }
}
