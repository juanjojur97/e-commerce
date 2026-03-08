package com.example.commerce.shared.config;

import com.example.commerce.catalog.application.service.ProductService;
import com.example.commerce.catalog.application.service.ProductServiceImpl;
import com.example.commerce.catalog.domain.repository.ProductRepository;
import com.example.commerce.catalog.infrastructure.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class CatalogConfig {
    @Bean
    public ProductService productService(ProductRepository productRepository, ProductMapper productMapper) {
        return new ProductServiceImpl(productRepository, productMapper);
    }
}
