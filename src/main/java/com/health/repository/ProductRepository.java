package com.health.repository;

import com.health.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Puedes agregar métodos personalizados aquí si los necesitas
    // Ejemplo:
    // List<Product> findByCategoryId(Integer categoryId);
    // List<Product> findByUnitPriceGreaterThan(Double price);
}