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
@RequestMapping("/api/v1/users/{userId}/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(
            @PathVariable UUID userId,
            @Valid @RequestBody CreateProductDto createProductDto
    ) {
        Product product = productService.create(userId, createProductDto.toProduct());
        return ResponseEntity.ok(ProductResponseDto.fromProduct(product));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getProductById(
            @PathVariable UUID productId
    ) {
        Product product = productService.getById(productId);
        return ResponseEntity.ok(ProductResponseDto.fromProduct(product));
    }

    @GetMapping
    public List<ProductResponseDto> getAllProductsByUserId(@PathVariable UUID userId) {
        return productService.getAllByUserId(userId).stream()
                .map(ProductResponseDto::fromProduct)
                .collect(Collectors.toList());
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> updateProduct(
            @PathVariable UUID userId,
            @PathVariable UUID productId,
            @Valid @RequestBody UpdateProductDto updateProductDto
    ) {
        Product product = productService.update(userId, productId, updateProductDto);
        return ResponseEntity.ok(ProductResponseDto.fromProduct(product));
    }

    @DeleteMapping("/{productId}")
    public void deleteProduct(
            @PathVariable UUID userId,
            @PathVariable UUID productId
    ) {
        productService.delete(userId, productId);
    }
}
