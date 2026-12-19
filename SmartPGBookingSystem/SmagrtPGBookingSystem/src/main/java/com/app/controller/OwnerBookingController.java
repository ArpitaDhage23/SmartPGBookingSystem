package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.dto.response.BookingResponse;
import com.app.service.BookingService;

@RestController
@RequestMapping("/owner/bookings")
public class OwnerBookingController {

    private final BookingService bookingService;

    public OwnerBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Get all bookings of owner's PGs
    @GetMapping("/{ownerId}")
    public ResponseEntity<List<BookingResponse>> getOwnerBookings(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByOwner(ownerId));
    }

    // Approve booking
    @PutMapping("/approve/{bookingId}")
    public ResponseEntity<BookingResponse> approveBooking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                bookingService.approveBooking(bookingId));
    }

    // Reject booking
    @PutMapping("/reject/{bookingId}")
    public ResponseEntity<BookingResponse> rejectBooking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                bookingService.rejectBooking(bookingId));
    }
}