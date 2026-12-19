package com.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.dto.response.OwnerDashboardResponse;
import com.app.service.OwnerDashboardService;

@RestController
@RequestMapping("/owner")
public class OwnerDashboardController {

    private final OwnerDashboardService ownerDashboardService;

    public OwnerDashboardController(
            OwnerDashboardService ownerDashboardService) {

        this.ownerDashboardService = ownerDashboardService;
    }

    @GetMapping("/dashboard/{ownerId}")
    public ResponseEntity<OwnerDashboardResponse> getDashboard(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(
                ownerDashboardService.getDashboard(ownerId));
    }
}