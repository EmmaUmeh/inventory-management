package com.inventory_management.dto.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductDto {

    private ProductDto() {

    }

    public record ProductResponse(
        @NotBlank String name,
        @NotBlank String description,
        @NotBlank String category,
        @NotBlank String quantity,
        @NotBlank String imageUrl,
        @NotNull 
        @DecimalMin(value = "0.01", message = "Invalid amount, price must be greater than zero")
        BigDecimal price

    ){

    }
}
