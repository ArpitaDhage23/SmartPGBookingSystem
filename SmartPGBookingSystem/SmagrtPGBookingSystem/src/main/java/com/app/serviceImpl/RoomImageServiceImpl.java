package com.app.serviceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.RoomImageResponse;
import com.app.entity.Room;
import com.app.entity.RoomImage;
import com.app.repository.RoomImageRepository;
import com.app.repository.RoomRepository;
import com.app.service.RoomImageService;

@Service
public class RoomImageServiceImpl implements RoomImageService {

    private final RoomImageRepository roomImageRepository;
    private final RoomRepository roomRepository;

    private final String uploadDir = "uploads/room/";

    public RoomImageServiceImpl(
            RoomImageRepository roomImageRepository,
            RoomRepository roomRepository) {

        this.roomImageRepository = roomImageRepository;
        this.roomRepository = roomRepository;
    }

    // =====================================================
    // UPLOAD ROOM IMAGE
    // =====================================================

    @Override
    public RoomImageResponse uploadImage(
            Long roomId,
            MultipartFile file) {

        try {

            // Find room
            Room room = roomRepository.findById(roomId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Room not found with id: " + roomId));

            // Check file
            if (file == null || file.isEmpty()) {
                throw new RuntimeException(
                        "Please select an image");
            }

            // Create upload directory
            Path directory = Paths.get(uploadDir);

            if (!Files.exists(directory)) {
                Files.createDirectories(directory);
            }

            // Get original file name
            String originalFileName =
                    file.getOriginalFilename();

            if (originalFileName == null ||
                    originalFileName.isBlank()) {

                throw new RuntimeException(
                        "Invalid file name");
            }

            // Create unique file name
            String fileName =
                    UUID.randomUUID()
                            + "_"
                            + originalFileName;

            Path filePath =
                    directory.resolve(fileName);

            // Save image physically
            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // URL stored in database
            String imageUrl =
                    "/uploads/room/" + fileName;

            // Create RoomImage
            RoomImage image =
                    new RoomImage();

            image.setRoom(room);
            image.setImageUrl(imageUrl);

            // Save in database
            RoomImage saved =
                    roomImageRepository.save(image);

            return mapToResponse(saved);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to upload room image",
                    e
            );
        }
    }

    // =====================================================
    // GET ALL IMAGES OF ONE ROOM
    // =====================================================

    @Override
    public List<RoomImageResponse> getImagesByRoom(
            Long roomId) {

        // Check room exists
        roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Room not found with id: " + roomId));

        return roomImageRepository
                .findByRoom_Id(roomId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // DELETE IMAGE
    // =====================================================

    @Override
    public void deleteImage(Long imageId) {

        RoomImage image =
                roomImageRepository.findById(imageId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Room image not found with id: "
                                                + imageId));

        // Delete physical file
        try {

            String imageUrl =
                    image.getImageUrl();

            if (imageUrl != null &&
                    !imageUrl.isBlank()) {

                Path filePath =
                        Paths.get("." + imageUrl);

                Files.deleteIfExists(filePath);
            }

        } catch (IOException e) {

            System.out.println(
                    "Could not delete physical image: "
                            + e.getMessage());
        }

        // Delete database record
        roomImageRepository.delete(image);
    }

    // =====================================================
    // MAP ENTITY TO RESPONSE
    // =====================================================

    private RoomImageResponse mapToResponse(
            RoomImage image) {

        RoomImageResponse response =
                new RoomImageResponse();

        response.setId(
                image.getId());

        if (image.getRoom() != null) {

            response.setRoomId(
                    image.getRoom().getId());
        }

        response.setImageUrl(
                image.getImageUrl());

        return response;
    }
}