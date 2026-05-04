package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class UploadImage {
    @Value("${upload_dir}")
    private String uploadDir;

    public String uploadToLocal(MultipartFile image) {
        if (image == null || image.isEmpty()) {
            return "";
        }

        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdir();
        }

        String fileName = UUID.randomUUID().toString() + image.getOriginalFilename();
        File dest = new File(uploadDir, fileName);

        try {
            image.transferTo(dest);
            return "/images/" + fileName;
        } catch (IOException e) {
            return "";
        }
    }
}