package com.bancow.producto.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.bancow.producto.dto.ProductDTO;
import com.bancow.producto.dto.ProductResponse;
import com.bancow.producto.exception.*;
import com.bancow.producto.model.Producto;
import com.bancow.producto.repository.ProductRepository;
import com.bancow.producto.service.ProductService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public ProductResponse create(ProductDTO request) {
        Producto product = Producto.builder()
                .name(request.name())
                .category(request.category())
                .price(request.price())
                .build();

        Producto saved = repository.save(product);
        return toResponse(saved);
    }

    @Override
    public ProductResponse findById(Long id) {
        Producto product = repository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException("Product not found *******"));
        
        if ("tecnologia".equals(product.getCategory())) { 
            System.out.println("Entro *******" + product.getCategory());
            throw new BusinessException("Regla de negocio: Los productos de la categoría Tecnología no pueden ser consultados...");
        }
        return toResponse(product);
    }

    @Override
    public List<ProductResponse> findByCategory(String category) {
        return repository.findByCategory(category)
                .stream()
                .map(this::toResponse)
                .toList();
    }
    @Override
	public List<ProductResponse> findByPriceBetween(Double min, Double max) {
		return repository.findByPriceBetween(min, max)
	            .stream()
	            .map(this::toResponse)
	            .toList();
	}
    private ProductResponse toResponse(Producto product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice()
        );
    }

	
}
