package com.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.app.dto.request.VerifyDocumentRequest;
import com.app.dto.response.DocumentResponse;
import com.app.enums.DocumentType;

public interface DocumentService {

    // Upload Document

DocumentResponse uploadDocument(Long ownerId,DocumentType documentType,MultipartFile file);

    // Get Document By Id
    DocumentResponse getDocumentById(Long id);

    // Get All Documents
    List<DocumentResponse> getAllDocuments();

    // Get Documents By Owner
    List<DocumentResponse> getDocumentsByOwner(Long ownerId);

    // Verify / Reject Document
    DocumentResponse verifyDocument(Long id, VerifyDocumentRequest request);

    // Delete Document
    void deleteDocument(Long id);

}