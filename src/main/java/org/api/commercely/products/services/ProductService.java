package org.api.commercely.products.services;

import lombok.RequiredArgsConstructor;
import org.api.commercely.products.dtos.*;
import org.api.commercely.products.entities.Product;
import org.api.commercely.products.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(Product product) {

        if (productRepository.existsByName(product.getName())) {
            throw new RuntimeException("Product name already exists");
        }

        return productRepository.save(product);
    }

    public Product getById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return product;
    }

    public List<Product> getAll() {
        List<Product> products = productRepository.findAll();

        return products;
    }

    public Product update(UUID id, UpdateProductDto updateProductDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (updateProductDto.getName() != null) product.setName(updateProductDto.getName());
        if (updateProductDto.getDescription() != null) product.setDescription(updateProductDto.getDescription());
        if (updateProductDto.getPrice() != null) product.setPrice(updateProductDto.getPrice());
        if (updateProductDto.getImageUrl() != null) product.setImageUrl(updateProductDto.getImageUrl());

        return productRepository.save(product);
    }

    public void delete(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }

        productRepository.deleteById(id);
    }
}
