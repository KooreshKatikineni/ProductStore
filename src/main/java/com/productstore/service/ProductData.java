
package com.productstore.service;

import com.productstore.model.Product;

import java.math.BigDecimal;
import java.util.List;

public class ProductData {

    public static List<Product> getProducts() {

        return List.of(

                // Electronics
                new Product(1, "Laptop", "Electronics",
                        new BigDecimal("55000.00"), 10),

                new Product(2, "Mouse", "Electronics",
                        new BigDecimal("500.00"), 25),

                new Product(3, "Keyboard", "Electronics",
                        new BigDecimal("1200.00"), 15),

                new Product(4, "Monitor", "Electronics",
                        new BigDecimal("12000.00"), 0),

                new Product(5, "Headphones", "Electronics",
                        new BigDecimal("2500.00"), 8),

                // Furniture
                new Product(6, "Chair", "Furniture",
                        new BigDecimal("4500.00"), 12),

                new Product(7, "Table", "Furniture",
                        new BigDecimal("8000.00"), 5),

                new Product(8, "Sofa", "Furniture",
                        new BigDecimal("25000.00"), 2),

                new Product(9, "Bookshelf", "Furniture",
                        new BigDecimal("6500.00"), 0),

                new Product(10, "Desk", "Furniture",
                        new BigDecimal("7000.00"), 4),

                // Clothing
                new Product(11, "T-Shirt", "Clothing",
                        new BigDecimal("499.00"), 30),

                new Product(12, "Jeans", "Clothing",
                        new BigDecimal("1499.00"), 20),

                new Product(13, "Jacket", "Clothing",
                        new BigDecimal("2999.00"), 0),

                new Product(14, "Shoes", "Clothing",
                        new BigDecimal("2499.00"), 10),

                new Product(15, "Cap", "Clothing",
                        new BigDecimal("299.00"), 15),

                // Groceries
                new Product(16, "Rice", "Groceries",
                        new BigDecimal("60.00"), 100),

                new Product(17, "Sugar", "Groceries",
                        new BigDecimal("45.00"), 80),

                new Product(18, "Milk", "Groceries",
                        new BigDecimal("30.00"), 0),

                new Product(19, "Oil", "Groceries",
                        new BigDecimal("150.00"), 50),

                new Product(20, "Wheat", "Groceries",
                        new BigDecimal("40.00"), 60)

        );
    }
}
