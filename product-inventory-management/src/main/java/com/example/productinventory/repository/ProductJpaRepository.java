package com.example.productinventory.repository;

import com.example.productinventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductJpaRepository
        extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByQuantityLessThan(Integer quantity);

    List<Product> findByPriceLessThanEqual(Double price);
}
