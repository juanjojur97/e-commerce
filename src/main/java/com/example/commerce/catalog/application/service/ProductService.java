package com.example.commerce.catalog.application.service;

import com.example.commerce.catalog.domain.filter.ProductFilter;
import com.example.commerce.catalog.infrastructure.dto.input.ProductRequestDto;
import com.example.commerce.catalog.infrastructure.dto.output.ProductResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    ProductResponseDto create(ProductRequestDto request);
    ProductResponseDto findById(Long id);
    List<ProductResponseDto> findAll();
    ProductResponseDto update(Long id, ProductRequestDto request);
    void delete(Long id);
    Page<ProductResponseDto> findAllWithFilters(ProductFilter filter, Pageable pageable);
}
