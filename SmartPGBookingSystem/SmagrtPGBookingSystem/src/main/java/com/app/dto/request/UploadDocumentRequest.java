package com.app.dto.request;

import org.springframework.web.multipart.MultipartFile;

import com.app.enums.DocumentType;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UploadDocumentRequest {

    @NotNull(message = "Owner ID is required")
    private Long ownerId;

    @NotNull(message = "Document Type is required")
    private DocumentType documentType;

    private MultipartFile file;
}