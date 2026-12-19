package com.app.serviceImpl;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.PGDocumentResponse;
import com.app.entity.Owner;
import com.app.entity.PG;
import com.app.entity.PGDocument;
import com.app.enums.VerificationStatus;
import com.app.repository.PGDocumentRepository;
import com.app.repository.PGRepository;
import com.app.service.PGDocumentService;

@Service
public class PGDocumentServiceImpl implements PGDocumentService {

    private final PGDocumentRepository pgDocumentRepository;
    private final PGRepository pgRepository;

    private final String uploadDir = "uploads/property-documents/";

    public PGDocumentServiceImpl(
            PGDocumentRepository pgDocumentRepository,
            PGRepository pgRepository) {

        this.pgDocumentRepository = pgDocumentRepository;
        this.pgRepository = pgRepository;
    }
    
    @Override
    public PGDocumentResponse uploadDocuments(
            Long pgId,
            MultipartFile ownershipProof,
            MultipartFile electricityBill,
            MultipartFile propertyTaxReceipt,
            MultipartFile rentalAgreement) {

        try {

            Files.createDirectories(Paths.get(uploadDir));

            PG pg = pgRepository.findById(pgId)
                    .orElseThrow(() -> new RuntimeException("PG Not Found"));

            PGDocument document = new PGDocument();

            document.setPg(pg);

            document.setOwnershipProof(saveFile(ownershipProof));

            document.setElectricityBill(saveFile(electricityBill));

            document.setPropertyTaxReceipt(saveFile(propertyTaxReceipt));

            document.setRentalAgreement(saveFile(rentalAgreement));

            document.setVerificationStatus(VerificationStatus.PENDING);

            PGDocument saved = pgDocumentRepository.save(document);

            return mapToResponse(saved);

        } catch (IOException e) {

            throw new RuntimeException("File Upload Failed");

        }

    }
    private String saveFile(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            return null;
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        Files.createDirectories(Paths.get(uploadDir));

        Path path = Paths.get(uploadDir, fileName);

        Files.copy(
                file.getInputStream(),
                path,
                StandardCopyOption.REPLACE_EXISTING);

        // Save URL path in database
        return "/uploads/property-documents/" + fileName;
    }
    
    @Override
    public List<PGDocumentResponse> getPendingDocuments() {

        return pgDocumentRepository.findAll()
                .stream()
                .filter(doc -> doc.getVerificationStatus() == VerificationStatus.PENDING)
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public PGDocumentResponse getDocumentByPG(Long pgId) {

        PGDocument document = pgDocumentRepository.findByPgId(pgId)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Document not found"));

        return mapToResponse(document);
    }
    
    @Override
    public PGDocumentResponse approveDocument(Long id) {

        PGDocument document = pgDocumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        document.setVerificationStatus(VerificationStatus.APPROVED);

        PG pg = document.getPg();
        pg.setVerificationStatus(VerificationStatus.APPROVED);

        pgRepository.save(pg);

        PGDocument saved = pgDocumentRepository.save(document);

        return mapToResponse(saved);
    }
    
    @Override
    public PGDocumentResponse rejectDocument(Long id, String remarks) {

        PGDocument document = pgDocumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        document.setVerificationStatus(VerificationStatus.REJECTED);
        document.setRemarks(remarks);

        PG pg = document.getPg();
        pg.setVerificationStatus(VerificationStatus.REJECTED);

        pgRepository.save(pg);

        PGDocument saved = pgDocumentRepository.save(document);

        return mapToResponse(saved);
    }
    
    private PGDocumentResponse mapToResponse(PGDocument document) {

        PGDocumentResponse response = new PGDocumentResponse();

        response.setId(document.getId());

        response.setPgId(document.getPg().getId());

        response.setPgName(document.getPg().getPgName());

        response.setOwnerId(document.getPg().getOwner().getId());

        response.setOwnerName(
                document.getPg().getOwner().getFirstName()
                + " "
                + document.getPg().getOwner().getLastName());

        response.setOwnershipProof(document.getOwnershipProof());

        response.setElectricityBill(document.getElectricityBill());

        response.setPropertyTaxReceipt(document.getPropertyTaxReceipt());

        response.setRentalAgreement(document.getRentalAgreement());

        response.setVerificationStatus(document.getVerificationStatus());

        response.setRemarks(document.getRemarks());

        return response;
    }
}