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
        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }

        return null;
    }

    public boolean removeProductById(long productId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId() == productId) {
                products.remove(i);
                return true;
            }
        }

        return false;
    }
}
