package com.example.demo.controller;

import com.example.demo.model.dto.ArtworkDTO;
import com.example.demo.model.entity.Artwork;
import com.example.demo.service.ArtworkService;
import com.example.demo.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ArtworkController {
    private final ArtworkService artworkService;
    private final CategoryService categoryService;

    public ArtworkController(ArtworkService artworkService, CategoryService categoryService) {
        this.artworkService = artworkService;
        this.categoryService = categoryService;
    }

    @GetMapping("/artworks")
    public String viewListArtworks(
            Model model,
            @RequestParam(name = "title", defaultValue = "") String title,
            @RequestParam(name = "category", required = false) Long categoryId,
            @RequestParam(name = "page", defaultValue = "1") Integer currentPage
    ) {
        Page<Artwork> artworks = artworkService.getData(title, categoryId, currentPage, 5);
        model.addAttribute("artworks", artworks.getContent());
        model.addAttribute("totalPages", artworks.getTotalPages());
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("title", title);
        model.addAttribute("category", categoryId);
        model.addAttribute("categories", categoryService.findAll());
        return "artworks";
    }

    @GetMapping("/add-artwork")
    public String addArtwork(
            Model model,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if (id == null) {
            model.addAttribute("artwork", new ArtworkDTO());

        } else {
            Artwork artwork = artworkService.findById(id);
            if (artwork == null) {
                return "redirect:/add-artwork";
            }
            model.addAttribute("artwork", artwork);
        }
        model.addAttribute("categories", categoryService.findAll());
        return "/artwork-form";
    }

    @PostMapping("/add-artwork")
    public String saveArtwork(
            @Valid @ModelAttribute("artwork") ArtworkDTO artworkDTO,
            BindingResult bindingResult,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if (bindingResult.hasErrors()) {
            return "artwork-form";
        }
        if (id == null) {
            artworkService.addArtwork(artworkDTO);

        } else {
            artworkService.updateArtwork(id, artworkDTO);
        }
        return "redirect:/artworks";
    }

    @GetMapping("/delete-artwork")
    public String deleteArtwork(@RequestParam("id") Long id) {
        artworkService.deleteArtwork(id);
        return "redirect:/artworks";
    }
}
