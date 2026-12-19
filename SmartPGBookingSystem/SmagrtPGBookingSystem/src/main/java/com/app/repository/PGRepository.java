package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.PG;
import com.app.enums.GenderAllowed;
import com.app.enums.VerificationStatus;

public interface PGRepository extends JpaRepository<PG, Long> {

    // =====================================================
    // OWNER
    // =====================================================

    List<PG> findByOwner_Id(Long ownerId);

    long countByOwner_Id(Long ownerId);

    // =====================================================
    // VERIFICATION
    // =====================================================

    List<PG> findByVerificationStatus(
            VerificationStatus verificationStatus
    );

    // =====================================================
    // SEARCH BY CITY
    // =====================================================

    List<PG> findByCityIgnoreCaseAndVerificationStatus(
            String city,
            VerificationStatus verificationStatus
    );

    // =====================================================
    // SEARCH BY GENDER
    // =====================================================

    List<PG> findByGenderAllowedAndVerificationStatus(
            GenderAllowed gender,
            VerificationStatus verificationStatus
    );

    // =====================================================
    // SEARCH BY RENT
    // =====================================================

    List<PG> findByRentPerMonthLessThanEqualAndVerificationStatus(
            Double rent,
            VerificationStatus verificationStatus
    );

    // =====================================================
    // SEARCH BY NAME
    // =====================================================

    List<PG> findByPgNameContainingIgnoreCaseAndVerificationStatus(
            String name,
            VerificationStatus verificationStatus
    );

    // =====================================================
    // AVAILABLE PGs
    // =====================================================

    List<PG> findByAvailableRoomsGreaterThanAndVerificationStatus(
            int rooms,
            VerificationStatus verificationStatus
    );
}