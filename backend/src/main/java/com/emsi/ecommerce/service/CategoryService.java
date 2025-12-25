package com.emsi.ecommerce.service;

import com.emsi.ecommerce.entity.CategoryEntity;
import com.emsi.ecommerce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    public CategoryEntity create(CategoryEntity c) {
        return categoryRepository.save(c);
    }
    
    public CategoryEntity update(Long id, CategoryEntity c) {
        Optional<CategoryEntity> existingCategory = categoryRepository.findById(id);
        if (existingCategory.isPresent()) {
            CategoryEntity category = existingCategory.get();
            category.setName(c.getName());
            category.setDescription(c.getDescription());
            return categoryRepository.save(category);
        }
        throw new RuntimeException("Category not found with id: " + id);
    }
    
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
    
    public CategoryEntity get(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }
    
    public List<CategoryEntity> list() {
        return categoryRepository.findAll();
    }
}

