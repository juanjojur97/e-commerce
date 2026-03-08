package com.example.commerce.catalog.infrastructure.mapper;

import com.example.commerce.catalog.domain.model.Product;
import com.example.commerce.catalog.infrastructure.dto.output.ProductResponseDto;
import com.example.commerce.catalog.infrastructure.persistence.entity.ProductJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDto toResponseDto(Product product);
    Product toDomain(ProductJpaEntity entity);
    ProductJpaEntity toEntity(Product product);
}
