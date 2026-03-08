package com.example.commerce.catalog.infrastructure.persistence.repository;

import com.example.commerce.catalog.domain.filter.ProductFilter;
import com.example.commerce.catalog.domain.model.Product;
import com.example.commerce.catalog.domain.repository.ProductRepository;
import com.example.commerce.catalog.infrastructure.mapper.ProductMapper;
import com.example.commerce.catalog.infrastructure.persistence.entity.ProductJpaEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductJpaRepository jpaRepository;
    private final ProductMapper mapper;

    @Override
    public Product save(Product product) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(product)));
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Page<Product> findAllWithFilters(ProductFilter filter, Pageable pageable) {
        Specification<ProductJpaEntity> spec = ProductSpecification.build(filter);
        return jpaRepository.findAll(spec, pageable).map(mapper::toDomain);
    }
}
