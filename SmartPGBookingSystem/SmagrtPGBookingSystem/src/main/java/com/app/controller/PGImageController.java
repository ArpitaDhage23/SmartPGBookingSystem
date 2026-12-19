package com.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.PGImageResponse;
import com.app.service.PGImageService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/pg-image")
@Tag(name = "PG Image APIs")
public class PGImageController {

    private final PGImageService pgImageService;

    public PGImageController(PGImageService pgImageService) {
        this.pgImageService = pgImageService;
    }

    // ==========================
    // Upload Image
    // ==========================

    @PostMapping("/upload/{pgId}")
    public ResponseEntity<PGImageResponse> uploadImage(
            @PathVariable Long pgId,
            @RequestParam("file") MultipartFile file) {

        PGImageResponse response =
                pgImageService.uploadImage(pgId, file);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    // ==========================
    // Get Images By PG
    // ==========================

    @GetMapping("/pg/{pgId}")
    public ResponseEntity<List<PGImageResponse>> getImagesByPG(
            @PathVariable Long pgId) {

        return ResponseEntity.ok(
                pgImageService.getImagesByPG(pgId)
        );
    }

    // ==========================
    // Delete Image
    // ==========================

    @DeleteMapping("/{imageId}")
    public ResponseEntity<String> deleteImage(
            @PathVariable Long imageId) {

        pgImageService.deleteImage(imageId);

        return ResponseEntity.ok(
                "Image deleted successfully."
        );
    }
}