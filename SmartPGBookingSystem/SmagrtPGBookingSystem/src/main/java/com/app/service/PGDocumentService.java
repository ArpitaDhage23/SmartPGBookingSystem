package com.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.PGDocumentResponse;

public interface PGDocumentService {

    // Owner uploads property documents
    PGDocumentResponse uploadDocuments(
            Long pgId,
            MultipartFile ownershipProof,
            MultipartFile electricityBill,
            MultipartFile propertyTaxReceipt,
            MultipartFile rentalAgreement);

    // Admin gets all pending documents
    List<PGDocumentResponse> getPendingDocuments();

    // Get documents of a PG
    PGDocumentResponse getDocumentByPG(Long pgId);

    // Admin approves documents
    PGDocumentResponse approveDocument(Long id);

    // Admin rejects documents
    PGDocumentResponse rejectDocument(Long id, String remarks);

}