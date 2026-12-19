package com.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.RoomImageResponse;

public interface RoomImageService {

    RoomImageResponse uploadImage(
            Long roomId,
            MultipartFile file);

    List<RoomImageResponse> getImagesByRoom(
            Long roomId);

    void deleteImage(Long imageId);
}