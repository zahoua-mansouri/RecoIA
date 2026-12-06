
package com.recoia.catalog_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.UUID;

@Service
public class ImageStorageService {

    @Value("${app.upload.dir:uploads/formations}")
    private String uploadDir;

    private static final Set<String> ALLOWED_TYPES = Set.of(
            "image/jpeg",
            "image/png",
            "image/webp"
    );

    public String store(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Veuillez sélectionner une image.");
        }

        if (file.getContentType() == null ||
                !ALLOWED_TYPES.contains(file.getContentType())) {
            throw new IllegalArgumentException(
                    "Format non autorisé. Utilisez JPG, PNG ou WEBP."
            );
        }

        Path directory = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(directory);

        String extension = switch (file.getContentType()) {
            case "image/jpeg" -> ".jpg";
            case "image/png" -> ".png";
            case "image/webp" -> ".webp";
            default -> throw new IllegalArgumentException("Format invalide.");
        };

        String filename = UUID.randomUUID() + extension;
        Path destination = directory.resolve(filename).normalize();

        if (!destination.startsWith(directory)) {
            throw new IllegalArgumentException("Chemin de fichier invalide.");
        }

        Files.copy(file.getInputStream(), destination);

        return "/uploads/formations/" + filename;
    }
}
