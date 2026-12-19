package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.RoomImageResponse;
import com.app.service.RoomImageService;

@RestController
@RequestMapping("/room-image")
@CrossOrigin(origins = "http://localhost:5173")
public class RoomImageController {

    private final RoomImageService roomImageService;

    public RoomImageController(
            RoomImageService roomImageService) {
        this.roomImageService = roomImageService;
    }

    // ==========================================
    // OWNER - UPLOAD ROOM IMAGE
    // ==========================================

    @PostMapping(
            value = "/upload/{roomId}",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<RoomImageResponse> uploadImage(
            @PathVariable Long roomId,
            @RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok(
                roomImageService.uploadImage(
                        roomId,
                        file
                )
        );
    }

    // ==========================================
    // USER - GET ALL ROOM IMAGES
    // ==========================================

    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<RoomImageResponse>> getImagesRoom(
            @PathVariable Long roomId) {

        return ResponseEntity.ok(
                roomImageService.getImagesByRoom(
                        roomId
                )
        );
    }

    // ==========================================
    // DELETE ROOM IMAGE
    // ==========================================

    @DeleteMapping("/{imageId}")
    public ResponseEntity<String> deleteImage(
            @PathVariable Long imageId) {

        roomImageService.deleteImage(imageId);

        return ResponseEntity.ok(
                "Room image deleted successfully"
        );
    }
}