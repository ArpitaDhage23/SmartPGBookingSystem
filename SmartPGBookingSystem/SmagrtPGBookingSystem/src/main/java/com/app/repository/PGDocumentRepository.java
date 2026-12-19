package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.entity.PGDocument;
import com.app.enums.VerificationStatus;

@Repository
public interface PGDocumentRepository
        extends JpaRepository<PGDocument, Long> {

    List<PGDocument> findByPgId(Long pgId);

    List<PGDocument> findByVerificationStatus(
            VerificationStatus status);

    void deleteByPgId(Long pgId);
}