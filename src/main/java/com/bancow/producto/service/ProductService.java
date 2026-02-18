package com.bancow.producto.service;


import java.util.List;

import com.bancow.producto.dto.ProductDTO;
import com.bancow.producto.dto.ProductResponse;

public interface ProductService {
    ProductResponse create(ProductDTO request);
    ProductResponse findById(Long id);
    List<ProductResponse> findByCategory(String category);
    
    List<ProductResponse> findByPriceBetween(Double min, Double max);

}
