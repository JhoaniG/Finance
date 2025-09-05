package com.example.financemanagement.impl;

import com.example.financemanagement.dto.CategoryDTO;
import com.example.financemanagement.dto.UserDTO;
import com.example.financemanagement.entity.Category;
import com.example.financemanagement.repository.CategoryRepository;
import com.example.financemanagement.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category=modelMapper.map(categoryDTO, Category.class);
        category = categoryRepository.save(category);
        return modelMapper.map(category, CategoryDTO.class);
    }

    @Override
    public CategoryDTO getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .map(category -> modelMapper.map(category, CategoryDTO.class))
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));

    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) {
        if (categoryRepository.existsById(id)) {
            Category category = modelMapper.map(categoryDTO, Category.class);
            category.setIdCategory(id);
            category = categoryRepository.save(category);
            return modelMapper.map(category, CategoryDTO.class);
        } else {
            throw new RuntimeException("Category not found with id: " + id);
        }

    }

    @Override
    public void deleteCategory(Long id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
        } else {
            throw new RuntimeException("Category not found with id: " + id);
        }

    }

    @Override
    public CategoryDTO findCategoryByName(String name) {
        return null;
    }

    @Override
    public List<CategoryDTO> getAllCategories() {
        List<Category> categories=categoryRepository.findAll();
        return categories.stream()
                .map(category -> modelMapper.map(category, CategoryDTO.class))
                .toList();
    }
}
