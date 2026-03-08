package com.example.commerce.catalog.application.service;

import com.example.commerce.catalog.domain.enums.ProductStatus;
import com.example.commerce.catalog.domain.filter.ProductFilter;
import com.example.commerce.catalog.domain.model.Product;
import com.example.commerce.catalog.domain.repository.ProductRepository;
import com.example.commerce.catalog.infrastructure.dto.input.ProductRequestDto;
import com.example.commerce.catalog.infrastructure.dto.output.ProductResponseDto;
import com.example.commerce.catalog.infrastructure.mapper.ProductMapper;
import com.example.commerce.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@RequiredArgsConstructor
public class ProductServiceImpl implements  ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductResponseDto create(ProductRequestDto request) {
        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .status(ProductStatus.ACTIVE)
                .build();
        return productMapper.toResponseDto(productRepository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto findById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::toResponseDto)
                .orElseThrow(() -> new BusinessException("Producto no encontrado con id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDto> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public ProductResponseDto update(Long id, ProductRequestDto request) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Producto no encontrado con id: " + id));

        Product updated = Product.builder()
                .id(existing.getId())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .status(existing.getStatus())
                .build();

        return productMapper.toResponseDto(productRepository.save(updated));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Producto no encontrado con id: " + id));
        productRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> findAllWithFilters(ProductFilter filter, Pageable pageable) {
        return productRepository.findAllWithFilters(filter, pageable)
                .map(productMapper::toResponseDto);
    }
}
