package com.example.demo.service;

import com.example.demo.model.dto.CategoryDTO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class GenerationData implements CommandLineRunner {
    private final CategoryService categoryService;
    private final ArtworkService artworkService;

    public GenerationData(CategoryService categoryService, ArtworkService artworkService) {
        this.artworkService = artworkService;
        this.categoryService = categoryService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryService.findAll().isEmpty() && artworkService.findAll().isEmpty()) {
            // Chèn dữ liễu mẫu
            CategoryDTO categoryDTO1 = CategoryDTO.builder()
                    .name("Category 1")
                    .description("Description 1")
                    .build();
            CategoryDTO categoryDTO2 = CategoryDTO.builder()
                    .name("Category 2")
                    .description("Description 2")
                    .build();
            CategoryDTO categoryDTO3 = CategoryDTO.builder()
                    .name("Category 3")
                    .description("Description 3")
                    .build();

            categoryService.addCategory(categoryDTO1);
            categoryService.addCategory(categoryDTO2);
            categoryService.addCategory(categoryDTO3);
        }
    }
}
