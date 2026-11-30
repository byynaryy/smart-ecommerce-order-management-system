package com.oomph;

import com.oomph.model.PremiumCustomer;
import com.oomph.model.Product;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        Product laptop = new Product("Laptop", 89999, 10);
        Product phone = new Product( "Phone", 59999, 20);
        Product keyboard = new Product( "Keyboard", 4999, 15);

        products.add(laptop);
        products.add(phone);
        products.add(keyboard);
    }
}