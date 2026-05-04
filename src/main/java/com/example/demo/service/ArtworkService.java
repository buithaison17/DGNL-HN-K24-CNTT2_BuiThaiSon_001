package com.example.demo.service;

import com.example.demo.model.dto.ArtworkDTO;
import com.example.demo.model.entity.Artwork;
import com.example.demo.repository.ArtworkRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ArtworkService {
    private final ArtworkRepository artworkRepository;
    private final CategoryService categoryService;
    private final UploadImage uploadImage;

    public ArtworkService(ArtworkRepository artworkRepository, CategoryService categoryService, UploadImage uploadImage) {
        this.artworkRepository = artworkRepository;
        this.categoryService = categoryService;
        this.uploadImage = uploadImage;
    }

    public List<Artwork> findAll() {
        return artworkRepository.findAll();
    }

    public Page<Artwork> getData(String title, Long categoryId, Integer page, Integer perPage) {
        Pageable pageable = PageRequest.of(page - 1, perPage);
        if (categoryId == null) {
            return artworkRepository.findByTitleContaining(title, pageable);
        }
        return artworkRepository.findByTitleContainingAndCategory(title, categoryService.findById(categoryId), pageable);
    }

    private Artwork mapToArtwork(ArtworkDTO artworkDTO) {
        return new Artwork(
                artworkDTO.getId(),
                artworkDTO.getTitle(),
                artworkDTO.getArtist(),
                artworkDTO.getPrice(),
                uploadImage.uploadToLocal(artworkDTO.getCoverImage()),
                artworkDTO.getReleaseDate(),
                artworkDTO.getStatus(),
                categoryService.findById(artworkDTO.getCategory())
        );
    }

    public void addArtwork(ArtworkDTO artworkDTO) {
        Artwork artwork = mapToArtwork(artworkDTO);
        artworkRepository.save(artwork);
    }

    public void updateArtwork(Long id, ArtworkDTO artworkDTO) {
        artworkDTO.setId(id);
        Artwork artwork = mapToArtwork(artworkDTO);
        if (artwork.getCoverImage() == null || artwork.getCoverImage().isBlank()) {
            artwork.setCoverImage(findById(id).getCoverImage());
        }
        artworkRepository.save(artwork);
    }

    public void deleteArtwork(Long id) {
        artworkRepository.deleteById(id);
    }

    public Artwork findById(Long id) {
        return artworkRepository.findById(id).orElse(null);
    }
}
