package com.example.productinventory.controller;

import com.example.productinventory.model.Product;
import com.example.productinventory.repository.ProductJdbcRepository;
import com.example.productinventory.repository.ProductJpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductJdbcRepository jdbcRepository;
    private final ProductJpaRepository jpaRepository;

    public ProductController(ProductJdbcRepository jdbcRepository,
                             ProductJpaRepository jpaRepository) {
        this.jdbcRepository = jdbcRepository;
        this.jpaRepository = jpaRepository;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return jdbcRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {

        Product product = jdbcRepository.findById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<String> addProduct(
            @RequestBody Product product) {

        jdbcRepository.save(product);

        return ResponseEntity.ok("Product added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        int rows = jdbcRepository.update(id, product);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Product updated successfully");
    }

    @PatchMapping("/{id}/stock/{quantity}")
    public ResponseEntity<String> updateStock(
            @PathVariable Long id,
            @PathVariable Integer quantity) {

        if (quantity < 0) {
            return ResponseEntity.badRequest().body("Quantity cannot be negative");
        }

        int rows = jdbcRepository.updateQuantity(id, quantity);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Product stock updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id) {

        int rows = jdbcRepository.delete(id);

        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Product deleted successfully");
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return jpaRepository.findByCategory(category);
    }

    @GetMapping("/name/{name}")
    public List<Product> getProductsByName(@PathVariable String name) {
        return jpaRepository.findByNameContainingIgnoreCase(name);
    }

    @GetMapping("/low-stock/{threshold}")
    public List<Product> getLowStockProducts(@PathVariable Integer threshold) {
        return jpaRepository.findByQuantityLessThan(threshold);
    }

    @GetMapping("/price-less-than/{price}")
    public List<Product> getProductsByMaxPrice(@PathVariable Double price) {
        return jpaRepository.findByPriceLessThanEqual(price);
    }
}
