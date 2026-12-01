package com.oomph.model;

import java.util.ArrayList;

public class ProductCatalog {
    private final ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        products.add(product);
    }

    public void displayProducts() {
        if(products.isEmpty()) {
            System.out.println("No products available in the catalog");
            return;
        }

        for(Product product: products) {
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


}
