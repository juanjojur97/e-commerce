package com.example.commerce.catalog.domain.model;

import com.example.commerce.catalog.domain.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private ProductStatus status;

    public void reduceStock(int quantity) {
        if (this.stock < quantity) {
            throw new IllegalStateException("Stock insuficiente para el producto: " + this.name);
        }
        this.stock -= quantity;
    }

    public boolean isAvailable() {
        return this.status == ProductStatus.ACTIVE && this.stock > 0;
    }
}
