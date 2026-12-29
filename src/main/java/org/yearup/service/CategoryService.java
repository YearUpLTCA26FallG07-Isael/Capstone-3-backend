package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        return categoryRepository.findById(categoryId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
    }

    public Category create(Category category)
    {
       return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {
        Category old = getById(categoryId);
        old.setName(category.getName());
        old.setDescription(category.getDescription());
        return categoryRepository.save(old);
    }

    public void delete(int categoryId)
    {
        getById(categoryId);
        categoryRepository.deleteById(categoryId);
    }
}
