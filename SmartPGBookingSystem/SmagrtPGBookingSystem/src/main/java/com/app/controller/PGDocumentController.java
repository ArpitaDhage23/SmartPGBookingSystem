package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.response.PGDocumentResponse;
import com.app.service.PGDocumentService;

@RestController
@RequestMapping("/pg-document")
@CrossOrigin("*")
public class PGDocumentController {

    private final PGDocumentService pgDocumentService;

    public PGDocumentController(PGDocumentService pgDocumentService) {
        this.pgDocumentService = pgDocumentService;
    }

    // Owner Upload PG Documents
    @PostMapping("/upload")
    public ResponseEntity<?> uploadDocument(
            @RequestParam("pgId") Long pgId,
            @RequestParam("ownershipProof") MultipartFile ownershipProof,
            @RequestParam("electricityBill") MultipartFile electricityBill,
            @RequestParam("propertyTaxReceipt") MultipartFile propertyTaxReceipt,
            @RequestParam("rentalAgreement") MultipartFile rentalAgreement) {

        System.out.println("PG ID = " + pgId);
        System.out.println("Ownership = " + ownershipProof.getOriginalFilename());
        System.out.println("Electricity = " + electricityBill.getOriginalFilename());
        System.out.println("Property Tax = " + propertyTaxReceipt.getOriginalFilename());
        System.out.println("Rental Agreement = " + rentalAgreement.getOriginalFilename());

        return ResponseEntity.ok(
                pgDocumentService.uploadDocuments(
                        pgId,
                        ownershipProof,
                        electricityBill,
                        propertyTaxReceipt,
                        rentalAgreement));
    }

    // Admin View All Pending Documents
    @GetMapping("/pending")
    public ResponseEntity<List<PGDocumentResponse>> getPendingDocuments() {
        return ResponseEntity.ok(pgDocumentService.getPendingDocuments());
    }

    // Admin Approve
    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approve(@PathVariable Long id) {

        pgDocumentService.approveDocument(id);

        return ResponseEntity.ok("PG Approved Successfully");
    }

    // Admin Reject
    @PutMapping("/reject/{id}")
    public ResponseEntity<String> reject(
            @PathVariable Long id,
            @RequestParam String reason) {

        pgDocumentService.rejectDocument(id, reason);

        return ResponseEntity.ok("PG Rejected Successfully");
    }
}