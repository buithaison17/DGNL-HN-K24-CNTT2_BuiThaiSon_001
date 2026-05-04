package com.example.demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "art_works")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "art_work_id")
    private Long id;
    @Column(name = "title", length = 150)
    private String title;
    @Column(name = "artist", nullable = false)
    private String artist;
    private Double price;
    private String coverImage;
    private LocalDate releaseDate;
    private Boolean status;
    @ManyToOne
    @JoinColumn(name = "category", referencedColumnName = "category_id")
    private Category category;
}
