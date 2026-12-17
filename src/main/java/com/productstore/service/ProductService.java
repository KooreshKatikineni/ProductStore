
package com.productstore.service;

import com.productstore.exception.InvalidProductException;
import com.productstore.model.Product;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {

    private final List<Product> products;

    public ProductService(List<Product> products) {

        if (products == null) {
            throw new InvalidProductException(
                    "Product list cannot be null"
            );
        }

        products.forEach(this::validateProduct);

        this.products = List.copyOf(products);
    }

    private void validateProduct(Product product) {

        if (product == null) {
            throw new InvalidProductException(
                    "Product cannot be null"
            );
        }

        if (product.id() <= 0) {
            throw new InvalidProductException(
                    "Product ID must be positive"
            );
        }

        if (product.name() == null || product.name().isBlank()) {
            throw new InvalidProductException(
                    "Product name cannot be empty"
            );
        }

        if (product.category() == null || product.category().isBlank()) {
            throw new InvalidProductException(
                    "Product category cannot be empty"
            );
        }

        if (product.price() == null ||
                product.price().compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidProductException(
                    "Product price cannot be negative or null"
            );
        }

        if (product.stock() < 0) {
            throw new InvalidProductException(
                    "Product stock cannot be negative"
            );
        }
    }

    // QUERY 1: Total stock value

    public BigDecimal calculateTotalStockValue() {

        return products.stream()
                .map(product ->
                        product.price().multiply(
                                BigDecimal.valueOf(product.stock())
                        )
                )
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // QUERY 2: Cheapest product in each category

    public Map<String, Product> findCheapestProductByCategory() {

        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.collectingAndThen(
                                Collectors.minBy(
                                        Comparator.comparing(Product::price)
                                ),
                                Optional::orElseThrow
                        )
                ));
    }

    // QUERY 3: Out-of-stock product names

    public List<String> findOutOfStockProductNames() {

        return products.stream()
                .filter(product -> product.stock() == 0)
                .map(Product::name)
                .sorted()
                .toList();
    }
}
