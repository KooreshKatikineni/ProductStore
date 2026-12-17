package com.productstore;

import com.productstore.model.Product;
import com.productstore.repository.ProductRepository;
import com.productstore.service.ProductData;
import com.productstore.service.ProductService;

import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            List<Product> products = ProductData.getProducts();

            ProductService productService =
                    new ProductService(products);

            ProductRepository repository =
                    new ProductRepository();

            System.out.println("===== PRODUCT STORE =====");

            // Query 1
            System.out.println("\nTotal Stock Value: "
                    + productService.calculateTotalStockValue());

            // Query 2
            System.out.println("\nCheapest Product By Category:");

            productService.findCheapestProductByCategory()
                    .forEach((category, product) ->
                            System.out.println(
                                    category + " -> " + product.name()
                            )
                    );

            // Query 3
            System.out.println("\nOut Of Stock Products:");

            productService.findOutOfStockProductNames()
                    .forEach(System.out::println);

            // Save products to PostgreSQL
            repository.saveAll(products);

            System.out.println("\n20 products saved to PostgreSQL.");

            // Load products from PostgreSQL
            List<Product> databaseProducts =
                    repository.findAll();

            System.out.println("\nProducts loaded from PostgreSQL: "
                    + databaseProducts.size());

            databaseProducts.forEach(System.out::println);

        } catch (SQLException exception) {

            System.err.println(
                    "Database operation failed: "
                            + exception.getMessage()
            );

            exception.printStackTrace();
        }
    }
}