package org.api.commercely.products.services;

import lombok.RequiredArgsConstructor;
import org.api.commercely.products.dtos.UpdateProductDto;
import org.api.commercely.products.entities.Product;
import org.api.commercely.products.repositories.ProductRepository;
import org.api.commercely.users.entities.User;
import org.api.commercely.users.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final UserService userService;

    // CREATE product for a specific user
    public Product create(UUID userId, Product product) {
        Optional<User> user = userService.getUserById(userId);

        if (user.isEmpty()) {
            throw new RuntimeException("User Not Found");
        }

        if (productRepository.existsByNameAndUser_Id(product.getName(), userId)) {
            throw new RuntimeException("Product Already Exist For User");
        }

        product.setUser(user.get());

        return productRepository.save(product);
    }


    // GET product by ID for a user
    public Product getById(UUID productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    // GET all products for a user
    public List<Product> getAllByUserId(UUID userId) {
        return productRepository.findAllByUser_Id(userId);
    }

    // UPDATE product for a user
    public Product update(UUID userId, UUID productId, UpdateProductDto updateProductDto) {
        Product product = productRepository.findByIdAndUser_Id(productId, userId)
                .orElseThrow(() -> new RuntimeException("Product Not Found For User"));

        if (updateProductDto.getName() != null) product.setName(updateProductDto.getName());
        if (updateProductDto.getDescription() != null) product.setDescription(updateProductDto.getDescription());
        if (updateProductDto.getPrice() != null) product.setPrice(updateProductDto.getPrice());
        if (updateProductDto.getImageUrl() != null) product.setImageUrl(updateProductDto.getImageUrl());

        return productRepository.save(product);
    }

    // DELETE product for a user
    public void delete(UUID userId, UUID productId) {
        Product product = productRepository.findByIdAndUser_Id(productId, userId)
                .orElseThrow(() -> new RuntimeException("Product Not Found For User"));

        productRepository.delete(product);
    }
}
