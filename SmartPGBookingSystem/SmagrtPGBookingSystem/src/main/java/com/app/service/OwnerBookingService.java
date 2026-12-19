package com.app.service;

import java.util.List;

import com.app.dto.response.OwnerBookingResponses;

public interface OwnerBookingService {
	
	List<OwnerBookingResponses> getOwnerBookings(Long ownerId);

	void approveBooking(Long bookingId);

	void rejectBooking(Long bookingId);

}
