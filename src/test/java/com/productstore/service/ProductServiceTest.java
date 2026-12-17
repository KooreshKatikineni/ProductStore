package com.productstore.service;

import com.productstore.exception.InvalidProductException;
import com.productstore.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(ProductData.getProducts());
    }

    @Test
    void shouldCalculateTotalStockValue() {

        BigDecimal result =
                productService.calculateTotalStockValue();

        assertEquals(
                0,
                new BigDecimal("866425.00").compareTo(result)
        );
    }

    @Test
    void shouldFindCheapestProductInEachCategory() {

        Map<String, Product> result =
                productService.findCheapestProductByCategory();

        assertEquals(4, result.size());

        assertEquals("Mouse", result.get("Electronics").name());
        assertEquals("Chair", result.get("Furniture").name());
        assertEquals("Cap", result.get("Clothing").name());
        assertEquals("Milk", result.get("Groceries").name());
    }

    @Test
    void shouldReturnOutOfStockProductsInOrder() {

        List<String> result =
                productService.findOutOfStockProductNames();

        assertEquals(
                List.of("Bookshelf", "Jacket", "Milk", "Monitor"),
                result
        );
    }

    @Test
    void shouldThrowExceptionForNegativeStock() {

        Product invalidProduct = new Product(
                21,
                "Invalid Product",
                "Electronics",
                new BigDecimal("100.00"),
                -5
        );

        assertThrows(
                InvalidProductException.class,
                () -> new ProductService(List.of(invalidProduct))
        );
    }
}