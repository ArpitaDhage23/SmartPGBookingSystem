package com.app.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.app.enums.GenderAllowed;
import com.app.enums.Status;
import com.app.enums.VerificationStatus;

import lombok.Data;

@Data
public class PGResponse {

    private Long id;

    private String pgName;

    private String ownerName;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private GenderAllowed genderAllowed;

    private int totalRooms;

    private int availableRooms;

    private double rentPerMonth;

    private String description;

    private List<AmenityResponse> amenities;

    private List<String> imageUrls;

    private VerificationStatus verificationStatus;

    private Long ownerId;

    private String ownerNameFromOwner;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Status status;
    
    private String googleLocation;


    // =====================================================
    // MANUAL GETTER / SETTER FOR VERIFICATION STATUS
    // =====================================================

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(
            VerificationStatus verificationStatus) {

        this.verificationStatus = verificationStatus;
    }

}