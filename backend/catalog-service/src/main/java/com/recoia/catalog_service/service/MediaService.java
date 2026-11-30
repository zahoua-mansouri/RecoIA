package com.recoia.catalog_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class MediaService {

    private final Path imageDirectory = Paths.get("uploads/images");
    private final Path videoDirectory = Paths.get("uploads/videos");

    public MediaService() throws IOException {
        Files.createDirectories(imageDirectory);
        Files.createDirectories(videoDirectory);
    }

    public String uploadImage(MultipartFile file) throws IOException {
        return saveFile(file, imageDirectory);
    }

    public String uploadVideo(MultipartFile file) throws IOException {
        return saveFile(file, videoDirectory);
    }

    private String saveFile(MultipartFile file, Path directory)
            throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Le fichier est vide.");
        }

        String originalName = file.getOriginalFilename();
        String extension = "";

        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(
                    originalName.lastIndexOf(".")
            );
        }

        String filename = UUID.randomUUID() + extension;

        Path destination = directory.resolve(filename);

        Files.copy(file.getInputStream(), destination);

        return destination.toString().replace("\\", "/");
    }
}
