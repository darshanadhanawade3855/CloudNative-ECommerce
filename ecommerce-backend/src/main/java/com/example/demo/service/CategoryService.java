package com.example.demo.service;

import com.example.demo.entity.Category;
import java.util.List;

public interface CategoryService {

    /**
     * Saves a new category to the database.
     */
    Category saveCategory(Category category);

    /**
     * Retrieves all categories from the database.
     */
    List<Category> getAllCategories();

    /**
     * Retrieves a single category by its unique ID.
     */
    Category getCategoryById(Long id);

    /**
     * Updates an existing category identified by its ID.
     */
    Category updateCategory(Long id, Category category);

    /**
     * Deletes a category from the database by its ID.
     */
    void deleteCategory(Long id);
}