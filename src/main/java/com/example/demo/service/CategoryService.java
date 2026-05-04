package com.example.demo.service;

import com.example.demo.model.dto.CategoryDTO;
import com.example.demo.model.entity.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Page<Category> getData(Integer page, Integer perPage) {
        Pageable pageable = PageRequest.of(page - 1, perPage);
        return categoryRepository.findAll(pageable);
    }

    private Category mapToCategory(CategoryDTO categoryDTO) {
        return Category.builder()
                .id(categoryDTO.getId())
                .name(categoryDTO.getName())
                .description(categoryDTO.getDescription())
                .build();
    }

    public void addCategory(CategoryDTO categoryDTO) {
        Category category = mapToCategory(categoryDTO);
        categoryRepository.save(category);
    }

    public void updateCategory(Long id, CategoryDTO categoryDTO) {
        categoryDTO.setId(id);
        Category category = mapToCategory(categoryDTO);
        categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
