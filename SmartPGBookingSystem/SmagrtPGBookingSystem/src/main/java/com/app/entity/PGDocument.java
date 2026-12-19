package com.app.entity;

import com.app.enums.VerificationStatus;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pg_documents")
@Data
public class PGDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pg_id")
    private PG pg;

    private String ownershipProof;

    private String electricityBill;

    private String propertyTaxReceipt;

    private String rentalAgreement;

    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus = VerificationStatus.PENDING;

    private String remarks;

}