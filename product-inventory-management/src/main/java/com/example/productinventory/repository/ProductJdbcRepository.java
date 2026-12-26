package com.example.productinventory.repository;

import com.example.productinventory.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ProductJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> findAll() {

        String sql = "SELECT * FROM products";

        return jdbcTemplate.query(sql, this::mapProduct);
    }

    public Product findById(Long id) {

        String sql = "SELECT * FROM products WHERE id = ?";

        List<Product> products = jdbcTemplate.query(sql, this::mapProduct, id);

        if (products.isEmpty()) {
            return null;
        }

        return products.get(0);
    }

    public int save(Product product) {

        String sql = """
                INSERT INTO products
                (name, category, quantity, price)
                VALUES (?, ?, ?, ?)
                """;

        return jdbcTemplate.update(
                sql,
                product.getName(),
                product.getCategory(),
                product.getQuantity(),
                product.getPrice()
        );
    }

    public int update(Long id, Product product) {

        String sql = """
                UPDATE products
                SET name = ?, category = ?, quantity = ?, price = ?
                WHERE id = ?
                """;

        return jdbcTemplate.update(
                sql,
                product.getName(),
                product.getCategory(),
                product.getQuantity(),
                product.getPrice(),
                id
        );
    }

    public int updateQuantity(Long id, Integer quantity) {

        String sql = "UPDATE products SET quantity = ? WHERE id = ?";

        return jdbcTemplate.update(sql, quantity, id);
    }

    public int delete(Long id) {

        String sql = "DELETE FROM products WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }

    private Product mapProduct(ResultSet rs, int rowNum) throws SQLException {

        Product product = new Product();

        product.setId(rs.getLong("id"));
        product.setName(rs.getString("name"));
        product.setCategory(rs.getString("category"));
        product.setQuantity(rs.getObject("quantity", Integer.class));
        product.setPrice(rs.getObject("price", Double.class));

        return product;
    }
}
