package com.gautamdev.GautamHotel.service;

import com.gautamdev.GautamHotel.exception.OurException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class LocalFileStorageService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    public String saveImage(MultipartFile file) {
        try {
            if (file == null || file.isEmpty()) return null;

            String original = file.getOriginalFilename();
            String ext = "";
            if (original != null && original.contains(".")) {
                ext = original.substring(original.lastIndexOf('.'));
            }

            String filename = System.currentTimeMillis() + "-" + UUID.randomUUID().toString() + ext;

            Path dir = Paths.get(uploadDir, "room-images");
            Files.createDirectories(dir);

            Path target = dir.resolve(filename);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            return "/room-images/" + filename;

        } catch (IOException e) {
            throw new OurException("Failed to store file: " + e.getMessage());
        }
    }
}
