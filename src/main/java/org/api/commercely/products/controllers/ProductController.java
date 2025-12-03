package org.api.commercely.products.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.api.commercely.products.dtos.*;
import org.api.commercely.products.entities.Product;
import org.api.commercely.products.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> create(@Valid @RequestBody CreateProductDto createProductDto) {
        Product product = productService.create(createProductDto.toProduct());
        return ResponseEntity.ok(ProductResponseDto.fromProduct(product));

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable UUID id) {
        Product product = productService.getById(id);
        return ResponseEntity.ok(ProductResponseDto.fromProduct(product));
    }

    @GetMapping
    public List<ProductResponseDto> getAll() {
        return productService.getAll().stream().map(ProductResponseDto::fromProduct).collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateProductDto updateProductDto
    ) {
        Product product = productService.update(id, updateProductDto);
        return ResponseEntity.ok(ProductResponseDto.fromProduct(product));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        productService.delete(id);
    }
}
