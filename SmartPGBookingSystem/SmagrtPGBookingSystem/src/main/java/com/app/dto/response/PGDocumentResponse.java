package com.app.dto.response;

import com.app.enums.VerificationStatus;

import lombok.Data;

@Data
public class PGDocumentResponse {

    private Long id;

    private Long pgId;

    private String pgName;

    private Long ownerId;

    private String ownerName;

    private String ownershipProof;

    private String electricityBill;

    private String propertyTaxReceipt;

    private String rentalAgreement;

    private VerificationStatus verificationStatus;

    private String remarks;

}