package com.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.app.dto.request.AddPGRequest;
import com.app.dto.response.PGResponse;
import com.app.service.PGService;

@RestController
@RequestMapping("/owner")
@CrossOrigin(origins = "http://localhost:5173")
public class OwnerPGController {

    private final PGService pgService;

    public OwnerPGController(PGService pgService) {
        this.pgService = pgService;
    }

    // ==========================
    // Get All PGs of Owner
    // ==========================

    @GetMapping("/my-pgs/{ownerId}")
    @ResponseStatus(HttpStatus.OK)
    public List<PGResponse> getMyPGs(@PathVariable Long ownerId) {

        return pgService.getPGsByOwner(ownerId);

    }

    // ==========================
    // Update PG
    // ==========================

    @PutMapping("/update-pg/{pgId}")
    @ResponseStatus(HttpStatus.OK)
    public PGResponse updatePG(
            @PathVariable Long pgId,
            @RequestBody AddPGRequest request) {

        return pgService.updatePG(pgId, request);

    }

    // ==========================
    // Delete PG
    // ==========================

    @DeleteMapping("/delete-pg/{pgId}")
    @ResponseStatus(HttpStatus.OK)
    public String deletePG(@PathVariable Long pgId) {

        pgService.deletePG(pgId);

        return "PG Deleted Successfully";

    }

}