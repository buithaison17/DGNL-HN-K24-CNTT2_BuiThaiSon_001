package com.example.demo.controller;

import com.example.demo.model.dto.CategoryDTO;
import com.example.demo.model.entity.Category;
import com.example.demo.service.CategoryService;
import com.example.demo.service.GenerationData;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public String viewListCategory(
            Model model,
            @RequestParam(value = "page", defaultValue = "1") Integer page
    ) {
        Page<Category> categories = categoryService.getData(page, 1);
        model.addAttribute("categories", categories.getContent());
        model.addAttribute("totalElements", categories.getTotalElements());
        model.addAttribute("totalPages", categories.getTotalPages());
        model.addAttribute("currentPage", page);
        return "categories";
    }

    @GetMapping("/add-category")
    public String addCategory(
            Model model,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if (id == null) {
            model.addAttribute("category", new CategoryDTO());
        } else {
            Category category = categoryService.findById(id);
            if (category == null) {
                return "redirect:/add-category";
            }
            model.addAttribute("category", category);
        }
        return "category-form";
    }

    @PostMapping("/add-category")
    public String saveCategory(
            @Valid @ModelAttribute("category") CategoryDTO categoryDTO,
            BindingResult bindingResult,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if (bindingResult.hasErrors()) {
            return "category-form";
        }
        if (id == null) {
            categoryService.addCategory(categoryDTO);
        } else {
            categoryService.updateCategory(id, categoryDTO);
        }
        return "redirect:/categories";
    }

    @GetMapping("delete-category")
    public String deleteCategory(@RequestParam("id") Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/categories";
    }
}
