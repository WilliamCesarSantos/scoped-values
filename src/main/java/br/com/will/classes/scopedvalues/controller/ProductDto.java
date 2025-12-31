package br.com.will.classes.scopedvalues.controller;


import java.math.BigDecimal;

public record ProductDto(
        Long id,
        String name,
        BigDecimal price
) {

    public ProductDto {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
    }
}
