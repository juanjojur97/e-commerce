package com.example.commerce.catalog.domain.filter;

import com.example.commerce.catalog.domain.enums.ProductStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ProductFilter {

    private String name;
    private Double minPrice;
    private Double maxPrice;
    private Integer minStock;
    private ProductStatus status;
}
