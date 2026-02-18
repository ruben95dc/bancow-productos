package com.bancow.producto.dto;

public record ProductResponse(
        Long id,
        String name,
        String category,
        Double price
) {}
