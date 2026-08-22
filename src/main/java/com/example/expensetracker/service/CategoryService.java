package com.example.expensetracker.service;

import com.example.expensetracker.entity.Category;
import com.example.expensetracker.exception.DuplicateResourceException;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category create(Category category) {
        if (categoryRepository.existsByNameIgnoreCase(category.getName())){
            throw new DuplicateResourceException("Category with name " + category.getName() + " already exists");
        }
        return categoryRepository.save(category);
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }
    public Category getById(Long id) {
        return categoryRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    public Category update(Long id, Category updatedCategory) {
        Category existing = getById(id);
        existing.setName(updatedCategory.getName());
        return categoryRepository.save(existing);

    }
    public void delete(Long id){
        Category existing = getById(id);
        categoryRepository.delete(existing);
    }

}
