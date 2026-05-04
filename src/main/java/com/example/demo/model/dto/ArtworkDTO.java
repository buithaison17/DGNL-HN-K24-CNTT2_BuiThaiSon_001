package com.example.demo.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ArtworkDTO {
    private Long id;
    @Length(min = 5, max = 150, message = "Tên tác phẩm có độ dài từ 5-150 ký tự")
    private String title;
    @NotBlank(message = "Tên nghệ sĩ không được trống")
    private String artist;
    private Double price;
    @NotNull(message = "Ngày phát hành không được trống")
    @PastOrPresent(message = "Ngày phát hành không hợp lệ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate releaseDate;
    private MultipartFile coverImage;
    private Boolean status;
    private Long category;
}
