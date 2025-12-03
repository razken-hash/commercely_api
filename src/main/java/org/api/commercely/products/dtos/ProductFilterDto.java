package org.api.commercely.products.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductFilterDto {

    private String name;

    private Double minPrice;

    private Double maxPrice;
}
