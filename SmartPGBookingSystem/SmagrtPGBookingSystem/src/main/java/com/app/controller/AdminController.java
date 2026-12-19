package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
import com.app.service.AdminService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin APIs", description = "Admin Operations")
public class AdminController {

    private final AdminService adminService;
    private final PasswordEncoder passwordEncoder;

    public AdminController(
            AdminService adminService,
            PasswordEncoder passwordEncoder) {

        this.adminService = adminService;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // ADMIN LOGIN
    // =========================

    @PostMapping("/login")
    public ResponseEntity<AdminLoginResponse> login(
            @RequestBody AdminLoginRequest request) {

        return ResponseEntity.ok(
                adminService.login(request)
        );
    }

    // =========================
    // ADMIN DASHBOARD
    // =========================

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponse> getDashboard() {

        return ResponseEntity.ok(
                adminService.getDashboard()
        );
    }

    // =========================
    // ADMIN PASSWORD
    // =========================

    @GetMapping("/admin-password")
    public String password() {

        return passwordEncoder.encode("admin123");
    }

    // =========================
    // GET ALL OWNERS
    // =========================

    @GetMapping("/owners")
    public ResponseEntity<List<OwnerResponse>> getAllOwners() {

        return ResponseEntity.ok(
                adminService.getAllOwners()
        );
    }

    // =========================
    // GET OWNER BY ID
    // =========================

    @GetMapping("/owners/{id}")
    public ResponseEntity<OwnerResponse> getOwnerById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                adminService.getOwnerById(id)
        );
    }

    // =========================
    // BLOCK OWNER
    // =========================

    @PutMapping("/owners/{id}/block")
    public ResponseEntity<String> blockOwner(
            @PathVariable Long id) {

        adminService.blockOwner(id);

        return ResponseEntity.ok(
                "Owner blocked successfully"
        );
    }

    // =========================
    // ACTIVATE OWNER
    // =========================

    @PutMapping("/owners/{id}/activate")
    public ResponseEntity<String> activateOwner(
            @PathVariable Long id) {

        adminService.activateOwner(id);

        return ResponseEntity.ok(
                "Owner activated successfully"
        );
    }

    // =========================
    // DELETE OWNER
    // =========================

    @DeleteMapping("/owners/{id}")
    public ResponseEntity<String> deleteOwner(
            @PathVariable Long id) {

        adminService.deleteOwner(id);

        return ResponseEntity.ok(
                "Owner deleted successfully"
        );
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(
                adminService.getAllUsers()
        );
    }
    
    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                adminService.getUserById(id)
        );
    }
    
    @PutMapping("/users/{id}/block")
    public ResponseEntity<String> blockUser(
            @PathVariable Long id) {

        adminService.blockUser(id);

        return ResponseEntity.ok(
                "User blocked successfully"
        );
    }
    
    @PutMapping("/users/{id}/activate")
    public ResponseEntity<String> activateUser(
            @PathVariable Long id) {

        adminService.activateUser(id);

        return ResponseEntity.ok(
                "User activated successfully"
        );
    }
    
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id) {

        adminService.deleteUser(id);

        return ResponseEntity.ok(
                "User deleted successfully"
        );
    }
    
    @GetMapping("/pgs")
    public ResponseEntity<List<PGResponse>> getAllPGs() {
        return ResponseEntity.ok(adminService.getAllPGs());
    }
    // =====================================================
    // PG MANAGEMENT
    // =====================================================


    // Get PG by ID
    @GetMapping("/pgs/{id}")
    public ResponseEntity<PGResponse> getPGById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                adminService.getPGById(id)
        );
    }

    // Delete PG
    @DeleteMapping("/pgs/{id}")
    public ResponseEntity<String> deletePG(
            @PathVariable Long id) {

        adminService.deletePG(id);

        return ResponseEntity.ok(
                "PG deleted successfully"
        );
   }
	    
	 // =====================================================
	 // ADMIN ROOM MANAGEMENT
	 // =====================================================
	
	 @GetMapping("/rooms")
	 public ResponseEntity<List<RoomResponse>> getAllRooms() {
	
	     return ResponseEntity.ok(
	             adminService.getAllRooms()
	     );
	 }
	
	
	 @GetMapping("/rooms/{id}")
	 public ResponseEntity<RoomResponse> getRoomById(
	         @PathVariable Long id) {
	
	     return ResponseEntity.ok(
	             adminService.getRoomById(id)
	     );
	 }
	
	
	 @DeleteMapping("/rooms/{id}")
	 public ResponseEntity<String> deleteRoom(
	         @PathVariable Long id) {
	
	     adminService.deleteRoom(id);
	
	     return ResponseEntity.ok(
	             "Room deleted successfully"
	     );
	 }
	 
	 @GetMapping("/bookings")
	 public ResponseEntity<List<BookingResponse>> getAllBookings() {

	     return ResponseEntity.ok(
	             adminService.getAllBookings()
	     );
	 }
	 
	 @GetMapping("/bookings/{id}")
	 public ResponseEntity<BookingResponse> getBookingById(
	         @PathVariable Long id) {

	     return ResponseEntity.ok(
	             adminService.getBookingById(id)
	     );
	 }
	 
	 @PutMapping("/bookings/{id}/cancel")
	 public ResponseEntity<String> cancelBooking(
	         @PathVariable Long id) {

	     adminService.cancelBooking(id);

	     return ResponseEntity.ok(
	             "Booking cancelled successfully"
	     );
	 }
	 
	 @DeleteMapping("/bookings/{id}")
	 public ResponseEntity<String> deleteBooking(
	         @PathVariable Long id) {

	     adminService.deleteBooking(id);

	     return ResponseEntity.ok(
	             "Booking deleted successfully"
	     );
	 }
	 
	// =====================================================
	// ADMIN PAYMENT MANAGEMENT
	// =====================================================

	@GetMapping("/payments")
	public ResponseEntity<List<PaymentResponse>> getAllPayments() {

	    return ResponseEntity.ok(
	            adminService.getAllPayments()
	    );
	}
	
	@GetMapping("/payments/{id}")
	public ResponseEntity<PaymentResponse> getPaymentById(
	        @PathVariable Long id) {

	    return ResponseEntity.ok(
	            adminService.getPaymentById(id)
	    );
	}
	
	@PutMapping("/payments/{paymentId}/refund")
	public ResponseEntity<String> refundPayment(
	        @PathVariable Long paymentId) {

	    adminService.refundPayment(paymentId);

	    return ResponseEntity.ok(
	            "Payment refunded successfully"
	    );
	}
	
	// =====================================================
	// ADMIN REVIEW MANAGEMENT
	// =====================================================

	// Get all reviews
	@GetMapping("/reviews")
	public ResponseEntity<List<ReviewResponse>> getAllReviews() {

	    return ResponseEntity.ok(
	            adminService.getAllReviews()
	    );
	}


	// Get review by ID
	@GetMapping("/reviews/{id}")
	public ResponseEntity<ReviewResponse> getReviewById(
	        @PathVariable Long id) {

	    return ResponseEntity.ok(
	            adminService.getReviewById(id)
	    );
	}


	// Delete review
	@DeleteMapping("/reviews/{id}")
	public ResponseEntity<String> deleteReview(
	        @PathVariable Long id) {

	    adminService.deleteReview(id);

	    return ResponseEntity.ok(
	            "Review deleted successfully"
	    );
	}

}