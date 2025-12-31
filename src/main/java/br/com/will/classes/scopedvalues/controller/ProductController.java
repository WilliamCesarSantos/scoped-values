package br.com.will.classes.scopedvalues.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static br.com.will.classes.scopedvalues.context.CorrelationContext.CORRELATION_ID;
import static br.com.will.classes.scopedvalues.context.CorrelationContext.CORRELATION_ID_HEADER;

@RestController
public class ProductController {

    private static final List<ProductDto> PRODUCTS = new ArrayList<>();

    public ProductController() {
        // Initialize with some sample products
        PRODUCTS.add(new ProductDto(1L, "Laptop", new BigDecimal("1299.99")));
        PRODUCTS.add(new ProductDto(2L, "Smartphone", new BigDecimal("799.99")));
        PRODUCTS.add(new ProductDto(3L, "Headphones", new BigDecimal("199.99")));
        PRODUCTS.add(new ProductDto(4L, "Tablet", new BigDecimal("499.99")));
        PRODUCTS.add(new ProductDto(5L, "Smart Watch", new BigDecimal("299.99")));
    }


    @GetMapping(
            path = "/api/products",
            produces = "application/json"
    )
    public ResponseEntity<List<ProductDto>> getProducts() {
        return ResponseEntity.ok()
                .header(CORRELATION_ID_HEADER, CORRELATION_ID.get())
                .body(PRODUCTS);
    }
}
