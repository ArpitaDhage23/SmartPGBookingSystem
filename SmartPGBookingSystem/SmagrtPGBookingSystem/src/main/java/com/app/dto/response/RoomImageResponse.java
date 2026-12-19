package com.app.dto.response;

import lombok.Data;

@Data
public class RoomImageResponse {

    private Long id;

    private Long roomId;

    private String imageUrl;
}