package org.yearup.service;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        // get all categories
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // get category by id
        return categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category category)
    {
        // create a new category
        return  categoryRepository.save(category);
    }

    public Optional<Category> updateCategory(int categoryId, Category category)
    {
        // update category and return the updated category
        return categoryRepository.findById(categoryId).map(existing -> {
            existing.setDescription(category.getDescription());
            existing.setName(category.getName());
            return categoryRepository.save(existing);
        });
    }

    public void delete(int categoryId)
    {
        this.categoryRepository.deleteById(categoryId);
    }
}
