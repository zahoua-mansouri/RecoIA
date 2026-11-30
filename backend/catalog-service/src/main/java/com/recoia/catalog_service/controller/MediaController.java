
package com.recoia.catalog_service.controller;

import com.recoia.catalog_service.service.MediaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/media")
@CrossOrigin(origins = "*")
public class MediaController {

    private final MediaService mediaService;

    public MediaController(MediaService mediaService) {
        this.mediaService = mediaService;
    }

    @PostMapping(
        value = "/image",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> uploadImage(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        String path = mediaService.uploadImage(file);

        return Map.of("imageUrl", path);
    }

    @PostMapping(
        value = "/video",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> uploadVideo(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        String path = mediaService.uploadVideo(file);

        return Map.of("videoUrl", path);
    }
}
