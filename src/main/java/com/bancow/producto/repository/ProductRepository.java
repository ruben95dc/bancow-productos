package com.bancow.producto.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bancow.producto.model.Producto;

import java.util.List;

public interface ProductRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategory(String category);
    
    @Query("SELECT p FROM Producto p WHERE p.price BETWEEN :min AND :max")
    List<Producto> findByPriceBetween(
            @Param("min") Double min,
            @Param("max") Double max
    );
}
