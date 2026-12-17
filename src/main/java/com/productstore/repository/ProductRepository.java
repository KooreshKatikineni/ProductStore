package com.productstore.repository;

import com.productstore.config.DBConnection;
import com.productstore.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    public void saveAll(List<Product> products) throws SQLException {

        String sql = """
                INSERT INTO products (id, name, category, price, stock)
                VALUES (?, ?, ?, ?, ?)
                ON CONFLICT (id) DO UPDATE SET
                    name = EXCLUDED.name,
                    category = EXCLUDED.category,
                    price = EXCLUDED.price,
                    stock = EXCLUDED.stock
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            for (Product product : products) {
                statement.setInt(1, product.id());
                statement.setString(2, product.name());
                statement.setString(3, product.category());
                statement.setBigDecimal(4, product.price());
                statement.setInt(5, product.stock());

                statement.addBatch();
            }

            statement.executeBatch();
        }
    }

    public List<Product> findAll() throws SQLException {

        String sql = """
                SELECT id, name, category, price, stock
                FROM products
                ORDER BY id
                """;

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Product product = new Product(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("category"),
                        resultSet.getBigDecimal("price"),
                        resultSet.getInt("stock")
                );

                products.add(product);
            }
        }

        return products;
    }
}