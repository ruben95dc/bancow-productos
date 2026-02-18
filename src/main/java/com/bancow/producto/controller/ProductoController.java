package com.bancow.producto.controller;



import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.bancow.producto.dto.ProductDTO;
import com.bancow.producto.dto.ProductResponse;
import com.bancow.producto.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/producto")
@RequiredArgsConstructor
@Tag(name = "Products", description = "API for managing products")
public class ProductoController {

    private final ProductService service;

    @Operation(summary = "Create a new product")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Get product by ID")
    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Get products by category")
    @GetMapping("/category/{category}")
    public List<ProductResponse> getByCategory(@PathVariable String category) {
        return service.findByCategory(category);
    }
    @GetMapping("/price-range")
    public List<ProductResponse> findByPriceBetween(
            @RequestParam Double min,
            @RequestParam Double max) {

        return service.findByPriceBetween(min, max);
    }
}
