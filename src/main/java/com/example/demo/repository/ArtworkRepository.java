package com.example.demo.repository;

import com.example.demo.model.entity.Artwork;
import com.example.demo.model.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    Page<Artwork> findByTitleContaining(String title, Pageable pageable);

    Page<Artwork> findByTitleContainingAndCategory(String title, Category category, Pageable pageable);
}
