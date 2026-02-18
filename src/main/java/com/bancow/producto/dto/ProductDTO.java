package com.bancow.producto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductDTO(
        @NotBlank String name,
        String category,
        @NotNull @Positive Double price
) {}
 