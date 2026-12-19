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

import com.app.dto.response.PGImageResponse;
import com.app.dto.response.PGResponse;
import com.app.entity.PG;
import com.app.entity.PGImage;
import com.app.repository.PGImageRepository;
import com.app.repository.PGRepository;
import com.app.service.PGImageService;

@Service
public class PGImageServiceImpl implements PGImageService {

    private final PGImageRepository pgImageRepository;
    private final PGRepository pgRepository;

    private final String uploadDir = "uploads/pg/";

    public PGImageServiceImpl(
            PGImageRepository pgImageRepository,
            PGRepository pgRepository) {

        this.pgImageRepository = pgImageRepository;
        this.pgRepository = pgRepository;
    }

    // =====================================================
    // UPLOAD IMAGE
    // =====================================================

    @Override
    public PGImageResponse uploadImage(
            Long pgId,
            MultipartFile file) {

        try {

            PG pg = pgRepository.findById(pgId)
                    .orElseThrow(() ->
                            new RuntimeException("PG not found"));

            if (file == null || file.isEmpty()) {
                throw new RuntimeException("Please select an image");
            }

            // Create upload directory
            Path directory = Paths.get(uploadDir);

            if (!Files.exists(directory)) {
                Files.createDirectories(directory);
            }

            // Original file name
            String originalFileName =
                    file.getOriginalFilename();

            if (originalFileName == null) {
                originalFileName = "image";
            }

            // Generate unique file name
            String fileName =
                    UUID.randomUUID()
                    + "_"
                    + originalFileName;

            // Physical file path
            Path filePath =
                    directory.resolve(fileName);

            // Save physical image
            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // URL stored in database
            String imageUrl =
                    "/uploads/pg/" + fileName;

            // Create database record
            PGImage image = new PGImage();

            image.setPg(pg);
            image.setImageUrl(imageUrl);

            PGImage savedImage =
                    pgImageRepository.save(image);

            return mapToResponse(savedImage);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to upload image",
                    e
            );
        }
    }

    // =====================================================
    // GET IMAGES BY PG
    // =====================================================

    @Override
    public List<PGImageResponse> getImagesByPG(
            Long pgId) {

        return pgImageRepository
                .findByPg_Id(pgId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // DELETE IMAGE
    // =====================================================

    @Override
    public void deleteImage(Long imageId) {

        PGImage image =
                pgImageRepository.findById(imageId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Image not found"));

        // Delete physical file also
        try {

            String imageUrl =
                    image.getImageUrl();

            if (imageUrl != null) {

                String fileName =
                        imageUrl.substring(
                                imageUrl.lastIndexOf("/") + 1
                        );

                Path filePath =
                        Paths.get(uploadDir)
                                .resolve(fileName);

                Files.deleteIfExists(filePath);
            }

        } catch (IOException e) {

            System.out.println(
                    "Unable to delete physical image: "
                    + e.getMessage()
            );
        }

        pgImageRepository.delete(image);
    }

    // =====================================================
    // MAP PG IMAGE TO RESPONSE
    // =====================================================

    private PGImageResponse mapToResponse(
            PGImage image) {

        PGImageResponse response =
                new PGImageResponse();

        response.setId(image.getId());

        response.setImageUrl(
                image.getImageUrl()
        );

        if (image.getPg() != null) {

            response.setPgId(
                    image.getPg().getId()
            );
        }

        return response;
    }
    
    private PGResponse mapToResponse(PG pg) {

        PGResponse response = new PGResponse();

        response.setId(pg.getId());
        response.setPgName(pg.getPgName());
        response.setAddress(pg.getAddress());
        response.setCity(pg.getCity());
        response.setState(pg.getState());
        response.setPincode(pg.getPincode());
        response.setGenderAllowed(pg.getGenderAllowed());
        response.setRentPerMonth(pg.getRentPerMonth());
        response.setDescription(pg.getDescription());

        // ================================
        // PG IMAGES
        // ================================

        if (pg.getImages() != null) {

            response.setImageUrls(
                pg.getImages()
                  .stream()
                  .map(PGImage::getImageUrl)
                  .toList()
            );

        } else {

            response.setImageUrls(List.of());
        }

        return response;
    }
}