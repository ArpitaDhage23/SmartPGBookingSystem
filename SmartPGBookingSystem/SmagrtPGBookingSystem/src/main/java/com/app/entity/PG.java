package com.app.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.app.enums.GenderAllowed;
import com.app.enums.Status;
import com.app.enums.VerificationStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "pgs")
@Data
public class PG {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String pgName;

    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false)
    private String address;

    private String city;

    private String state;

    private String pincode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GenderAllowed genderAllowed;

    private int totalRooms;

    private int availableRooms;

    private double rentPerMonth;

    private String description;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Many PGs belong to one Owner
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    // One PG can have multiple images
    @OneToMany(mappedBy = "pg", cascade = CascadeType.ALL)
    private List<PGImage> images;

    // One PG can have multiple rooms
    @OneToMany(mappedBy = "pg", cascade = CascadeType.ALL)
    private List<Room> rooms;
    
 // One PG can have multiple amenities
    @OneToMany(mappedBy = "pg", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Amenity> amenities;
    
    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus = VerificationStatus.PENDING;
    
    @Column(length = 500)
    private String googleLocation;

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

}