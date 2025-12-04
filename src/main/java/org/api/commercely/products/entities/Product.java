package org.api.commercely.products.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.api.commercely.users.entities.User;

import java.util.UUID;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank(message = "Product name can't be empty")
    @Size(max = 100, message = "Name can't exceed 1000 characters")
    @Column(unique = true, nullable = false, length = 100)
    private String name;

    @Size(max = 1000, message = "Description can't exceed 1000 characters")
    @Column(length = 10000)
    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    @Column(nullable = false)
    private Double price;

    @Size(max = 255)
    @Column(name = "image_url")
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
