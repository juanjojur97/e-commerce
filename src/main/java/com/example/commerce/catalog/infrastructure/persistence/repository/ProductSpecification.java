package com.example.commerce.catalog.infrastructure.persistence.repository;

import com.example.commerce.catalog.domain.enums.ProductStatus;
import com.example.commerce.catalog.domain.filter.ProductFilter;
import com.example.commerce.catalog.infrastructure.persistence.entity.ProductJpaEntity;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    private ProductSpecification() {}

    public static Specification<ProductJpaEntity> hasName(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isBlank()) return cb.conjunction();
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<ProductJpaEntity> hasMinPrice(Double minPrice) {
        return (root, query, cb) -> {
            if (minPrice == null) return cb.conjunction();
            return cb.greaterThanOrEqualTo(root.get("price"), minPrice);
        };
    }

    public static Specification<ProductJpaEntity> hasMaxPrice(Double maxPrice) {
        return (root, query, cb) -> {
            if (maxPrice == null) return cb.conjunction();
            return cb.lessThanOrEqualTo(root.get("price"), maxPrice);
        };
    }

    public static Specification<ProductJpaEntity> hasMinStock(Integer minStock) {
        return (root, query, cb) -> {
            if (minStock == null) return cb.conjunction();
            return cb.greaterThanOrEqualTo(root.get("stock"), minStock);
        };
    }

    public static Specification<ProductJpaEntity> hasStatus(ProductStatus status) {
        return (root, query, cb) -> {
            if (status == null) return cb.conjunction();
            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<ProductJpaEntity> build(ProductFilter filter) {
        return Specification
                .where(hasName(filter.getName()))
                .and(hasMinPrice(filter.getMinPrice()))
                .and(hasMaxPrice(filter.getMaxPrice()))
                .and(hasMinStock(filter.getMinStock()))
                .and(hasStatus(filter.getStatus()));
    }
}
