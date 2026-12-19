package com.app.serviceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.request.VerifyDocumentRequest;
import com.app.dto.response.DocumentResponse;
import com.app.entity.Document;
import com.app.entity.Owner;
import com.app.enums.DocumentType;
import com.app.enums.VerificationStatus;
import com.app.repository.DocumentRepository;
import com.app.repository.OwnerRepository;
import com.app.service.DocumentService;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final OwnerRepository ownerRepository;

    private final String uploadDir = "uploads/documents/";

    public DocumentServiceImpl(DocumentRepository documentRepository,
                               OwnerRepository ownerRepository) {
        this.documentRepository = documentRepository;
        this.ownerRepository = ownerRepository;
    }

    @Override
    public DocumentResponse uploadDocument(
            Long ownerId,
            DocumentType documentType,
            MultipartFile file){

    	Owner owner = ownerRepository.findById(ownerId)
    	        .orElseThrow(() -> new RuntimeException("Owner not found"));

        

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Please select a file.");
        }

        try {

            Files.createDirectories(Paths.get(uploadDir));

            String fileName =
                    UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path filePath = Paths.get(uploadDir + fileName);

            Files.copy(file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING);

            Document document = new Document();

            document.setOwner(owner);
            document.setDocumentType(documentType);
            document.setDocumentUrl("/uploads/documents/" + fileName);

            document.setVerificationStatus(
                    VerificationStatus.PENDING);

            document.setCreatedAt(LocalDateTime.now());

            Document saved =
                    documentRepository.save(document);

            return mapToResponse(saved);

        }
        catch (IOException e) {

            throw new RuntimeException(
                    "Unable to upload file.");

        }

    }

    @Override
    public DocumentResponse getDocumentById(Long id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        return mapToResponse(document);

    }

    @Override
    public List<DocumentResponse> getAllDocuments() {

        return documentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public List<DocumentResponse> getDocumentsByOwner(Long ownerId) {

        return documentRepository.findByOwner_Id(ownerId)
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public DocumentResponse verifyDocument(Long id,
                                           VerifyDocumentRequest request) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        document.setVerificationStatus(
                request.getVerificationStatus());

        document.setRemarks(
                request.getRemarks());

        Document updated =
                documentRepository.save(document);

        return mapToResponse(updated);

    }

    @Override
    public void deleteDocument(Long id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        documentRepository.delete(document);

    }

    private DocumentResponse mapToResponse(Document document) {

        DocumentResponse response =
                new DocumentResponse();

        response.setId(document.getId());

        response.setOwnerId(document.getOwner().getId());

        response.setOwnerName(
                document.getOwner().getFirstName()
                        + " "
                        + document.getOwner().getLastName());

        response.setDocumentType(
                document.getDocumentType());

        response.setDocumentUrl(
                document.getDocumentUrl());

        response.setVerificationStatus(
                document.getVerificationStatus());

        response.setRemarks(
                document.getRemarks());

        return response;

    }

}