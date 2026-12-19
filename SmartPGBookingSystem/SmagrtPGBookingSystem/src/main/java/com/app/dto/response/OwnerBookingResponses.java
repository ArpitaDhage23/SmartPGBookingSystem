package com.app.dto.response;

import java.time.LocalDate;

import com.app.enums.BookingStatus;

import lombok.Data;

@Data
public class OwnerBookingResponses {

    private Long bookingId;

    private String userName;

    private String pgName;

    private String roomName;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private int numberOfBeds;

    private double totalAmount;

    private BookingStatus status;
}