package com.app.service;

import java.util.List;

import com.app.dto.request.AdminLoginRequest;
import com.app.dto.response.AdminDashboardResponse;
import com.app.dto.response.AdminLoginResponse;
import com.app.dto.response.BookingResponse;
import com.app.dto.response.OwnerResponse;
import com.app.dto.response.PGResponse;
import com.app.dto.response.PaymentResponse;
import com.app.dto.response.ReviewResponse;
import com.app.dto.response.RoomResponse;
import com.app.dto.response.UserResponse;

public interface AdminService {

    AdminLoginResponse login(AdminLoginRequest request);

    AdminDashboardResponse getDashboard();

    // Owners
    List<OwnerResponse> getAllOwners();

    OwnerResponse getOwnerById(Long id);

    void blockOwner(Long id);

    void activateOwner(Long id);

    void deleteOwner(Long id);

    // Users
    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    void blockUser(Long id);

    void activateUser(Long id);

    void deleteUser(Long id);
    
    //pg 
    List<PGResponse> getAllPGs();

    PGResponse getPGById(Long id);

    void deletePG(Long id);
	    
	 // ADMIN ROOM MANAGEMENT
	
	
	 List<RoomResponse> getAllRooms();
	
	 RoomResponse getRoomById(Long id);
	
	 void deleteRoom(Long id);
	 
	 //Room 
	 List<BookingResponse> getAllBookings();

	 BookingResponse getBookingById(Long id);

	 void cancelBooking(Long id);

	 void deleteBooking(Long id);
	 
	// =========================
	// PAYMENT MANAGEMENT
	// =========================

	List<PaymentResponse> getAllPayments();

	PaymentResponse getPaymentById(Long id);

	
	 
	 void refundPayment(Long paymentId);
	 
	 
	 List<ReviewResponse> getAllReviews();

	 ReviewResponse getReviewById(Long id);

	 void deleteReview(Long id);
}

