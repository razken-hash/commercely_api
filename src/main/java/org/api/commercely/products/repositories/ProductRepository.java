package org.api.commercely.products.repositories;

import org.api.commercely.products.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsByNameAndUser_Id(String name, UUID userId);

    List<Product> findAllByUser_Id(UUID userId);
    
    Optional<Product> findByIdAndUser_Id(UUID id, UUID userId);
}
