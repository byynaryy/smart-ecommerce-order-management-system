package com.oomph.model;

import java.util.HashSet;
import java.util.Set;

public class CategoryManager {
    private final Set<String> categories = new HashSet<>();

    public boolean addCategory(String category) {
        if(category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category can not be null or blank");
        }

        return categories.add(category.trim().toLowerCase());
    }

    public boolean removeCategory(String category) {
        if (category == null || category.isBlank()) {
            return false;
        }
        return categories.remove(category.trim().toLowerCase());
    }

    public boolean containsCategory(String category) {
        if (category == null || category.isBlank()) {
            return false;
        }

        return categories.contains(category.trim().toLowerCase());
    }

    public void displayCategories() {
        if (categories.isEmpty()) {
            System.out.println("No categories available.");
            return;
        }

        for (String category : categories) {
            System.out.println(category);
        }
    }

    public int getCategoryCount() {
        return categories.size();
    }
}
