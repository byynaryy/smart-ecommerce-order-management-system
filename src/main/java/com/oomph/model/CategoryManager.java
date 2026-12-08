package com.oomph.model;

import java.util.HashSet;
import java.util.Set;

public class CategoryManager {
    private final Set<String> categories = new HashSet<>();

    public boolean addCategory(String category) {
        if(category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category can not be null");
        }

        return categories.add(category);
    }

    public boolean removeCategory(String category) {
        return categories.remove(category);
    }

    public boolean containsCategory(String category) {
        return categories.contains(category);
    }

    public void displayCategories() {
        for (String category : categories) {
            System.out.println(category +" ");
        }
    }

    public int getCategoryCount() {
        return categories.size();
    }
}
