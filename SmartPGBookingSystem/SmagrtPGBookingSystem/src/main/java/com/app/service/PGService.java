package com.app.service;

import java.util.List;

import com.app.dto.request.AddPGRequest;
import com.app.dto.response.PGResponse;
import com.app.enums.GenderAllowed;

public interface PGService {

    // =========================
    // ADD PG
    // =========================

    PGResponse addPG(AddPGRequest request);

    // =========================
    // GET PG BY ID
    // =========================

    PGResponse getPGById(Long id);

    // =========================
    // GET ALL APPROVED PGs
    // =========================

    List<PGResponse> getAllPGs();

    // =========================
    // GET PGs BY OWNER
    // =========================

    List<PGResponse> getPGsByOwner(Long ownerId);

    // =========================
    // UPDATE PG
    // =========================

    PGResponse updatePG(Long id, AddPGRequest request);

    // =========================
    // DELETE PG
    // =========================

    void deletePG(Long id);

    // =========================
    // SEARCH
    // =========================

    List<PGResponse> searchByCity(String city);

    List<PGResponse> searchByGender(GenderAllowed gender);

    List<PGResponse> searchByRent(Double rent);

    List<PGResponse> searchByName(String name);

    // =========================
    // AVAILABLE PGs
    // =========================

    List<PGResponse> availablePGs();
}