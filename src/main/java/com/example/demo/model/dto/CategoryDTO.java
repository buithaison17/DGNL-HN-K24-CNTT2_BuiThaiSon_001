package com.example.demo.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.validator.constraints.Length;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CategoryDTO {
    private Long id;
    @Length(min = 5, max = 150, message = "Tên danh mục có độ dài từ 5-150 ký tự")
    private String name;
    private String description;
}
