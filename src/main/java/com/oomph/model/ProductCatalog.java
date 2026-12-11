package com.oomph.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ProductCatalog {
    private final Map<Long, Product> products = new HashMap<>();

    public boolean addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        if (findProductById(product.getProductId()) != null) {
            throw new IllegalArgumentException("Product ID already exists");
        }

        return products.putIfAbsent(product.getProductId(), product) == null;
    }

    public void displayProducts() {
        if(products.isEmpty()) {
            System.out.println("No products available in the catalog");
            return;
        }

        for(Product product: products.values()) {
            product.displayProductDetails();
            System.out.println("_______________________________________________");
        }
    }

    public Product findProductById(long productId) {
        return products.get(productId);
    }

    public boolean removeProductById(long productId) {
        return products.remove(productId) != null;
    }

    public int getProductCount() {
        return products.size();
    }
}
