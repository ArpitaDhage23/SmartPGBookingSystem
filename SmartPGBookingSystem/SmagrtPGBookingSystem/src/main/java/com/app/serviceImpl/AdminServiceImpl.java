package com.app.serviceImpl;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
import com.app.entity.Admin;
import com.app.entity.Booking;
import com.app.entity.Owner;
import com.app.entity.PG;
import com.app.entity.Payment;
import com.app.entity.Review;
import com.app.entity.Room;
import com.app.entity.User;
import com.app.enums.PaymentStatus;
import com.app.enums.Status;
import com.app.repository.AdminRepository;
import com.app.repository.BookingRepository;
import com.app.repository.OwnerRepository;
import com.app.repository.PGDocumentRepository;
import com.app.repository.PGRepository;
import com.app.repository.PaymentRepository;
import com.app.repository.ReviewRepository;
import com.app.repository.RoomRepository;
import com.app.repository.UserRepository;
import com.app.security.JwtUtil;
import com.app.service.AdminService;

import jakarta.transaction.Transactional;



@Service
public class AdminServiceImpl implements AdminService {


    private static final Logger logger =
            LoggerFactory.getLogger(AdminServiceImpl.class);



    private final AdminRepository adminRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;



    private final UserRepository userRepository;

    private final OwnerRepository ownerRepository;

    private final PGRepository pgRepository;

    private final RoomRepository roomRepository;

    private final BookingRepository bookingRepository;

    private final PaymentRepository paymentRepository;

    private final ReviewRepository reviewRepository;
    
    private final PGDocumentRepository pgDocumentRepository;
    
    
    

    public AdminServiceImpl(

            AdminRepository adminRepository,

            PasswordEncoder passwordEncoder,

            JwtUtil jwtUtil,

            UserRepository userRepository,

            OwnerRepository ownerRepository,

            PGRepository pgRepository,

            RoomRepository roomRepository,

            BookingRepository bookingRepository,

            PaymentRepository paymentRepository,

            ReviewRepository reviewRepository,

            PGDocumentRepository pgDocumentRepository) {

        this.adminRepository = adminRepository;

        this.passwordEncoder = passwordEncoder;

        this.jwtUtil = jwtUtil;

        this.userRepository = userRepository;

        this.ownerRepository = ownerRepository;

        this.pgRepository = pgRepository;

        this.roomRepository = roomRepository;

        this.bookingRepository = bookingRepository;

        this.paymentRepository = paymentRepository;

        this.reviewRepository = reviewRepository;

        this.pgDocumentRepository = pgDocumentRepository;
    }

    // =====================================================
    // ADMIN LOGIN





    @Override
    public AdminLoginResponse login(AdminLoginRequest request) {



        logger.info(
                "Email received: {}",
                request.getEmail()
        );



        Admin admin =
                adminRepository
                .findByEmail(request.getEmail())

                .orElseThrow(
                        () -> new RuntimeException("Admin not found")
                );





        boolean isMatch =
                passwordEncoder.matches(
                        request.getPassword(),
                        admin.getPassword()
                );




        logger.info(
                "Password Match: {}",
                isMatch
        );





        if(!isMatch){

            throw new RuntimeException(
                    "Invalid Password"
            );

        }




        String token =
                jwtUtil.generateToken(
                        admin.getEmail()
                );





        return new AdminLoginResponse(
                token,
                "Admin Login Successful"
        );


    }

    @Override
    public AdminDashboardResponse getDashboard() {

        long totalUsers = userRepository.count();

        long totalOwners = ownerRepository.count();

        long totalPGs = pgRepository.count();

        long totalRooms = roomRepository.count();

        long totalBookings = bookingRepository.count();

        long totalPayments = paymentRepository.count();

        long totalReviews = reviewRepository.count();

        return new AdminDashboardResponse(
                totalUsers,
                totalOwners,
                totalPGs,
                totalRooms,
                totalBookings,
                totalPayments,
                totalReviews
        );
    }


    @Override
    public List<OwnerResponse> getAllOwners() {

        return ownerRepository.findAll()
                .stream()
                .map(this::mapToOwnerResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OwnerResponse getOwnerById(Long id) {

        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Owner not found"));

        return mapToOwnerResponse(owner);
    }

    @Override
    public void blockOwner(Long id) {

        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Owner not found"));

        owner.setStatus(Status.REJECTED);

        ownerRepository.save(owner);
    }

    @Override
    public void activateOwner(Long id) {

        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Owner not found"));

        owner.setStatus(Status.ACTIVE);

        ownerRepository.save(owner);
    }

    @Override
    public void deleteOwner(Long id) {

        if (!ownerRepository.existsById(id)) {

            throw new RuntimeException("Owner not found");
        }

        ownerRepository.deleteById(id);
    }

    
    private OwnerResponse mapToOwnerResponse(Owner owner) {

        OwnerResponse response = new OwnerResponse();

        response.setId(owner.getId());

        response.setFirstName(owner.getFirstName());

        response.setLastName(owner.getLastName());

        response.setEmail(owner.getEmail());

        response.setPhone(owner.getPhone());

        response.setAddress(owner.getAddress());

        response.setVerified(owner.isVerified());

        response.setStatus(owner.getStatus());

        return response;
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return mapToUserResponse(user);
    }

    @Override
    public void blockUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setStatus(Status.REJECTED);

        userRepository.save(user);
    }
    @Override
    public void activateUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setStatus(Status.ACTIVE);

        userRepository.save(user);
    }
    @Override
    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {

            throw new RuntimeException("User not found");
        }

        userRepository.deleteById(id);
    }
    
    private UserResponse mapToUserResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setGender(user.getGender());
        response.setAddress(user.getAddress());
        response.setRole(user.getRole());
        response.setStatus(user.getStatus());

        return response;
    }

 /// =====================================================
    // PG MANAGEMENT
    // =====================================================

    @Override
    public List<PGResponse> getAllPGs() {

        return pgRepository.findAll()
                .stream()
                .map(this::mapToPGResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PGResponse getPGById(Long id) {

        PG pg =
                pgRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "PG not found"
                                )
                        );

        return mapToPGResponse(pg);
    }

    // =====================================================
    // DELETE PG
    // =====================================================

    @Override
    @Transactional
    public void deletePG(Long id) {

        PG pg =
                pgRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "PG not found"
                                )
                        );

        /*
         * First delete PG documents.
         *
         * pg_documents contains pg_id foreign key.
         */
        pgDocumentRepository.deleteByPgId(id);

        /*
         * PG has cascade = CascadeType.ALL
         * for images, rooms and amenities.
         *
         * Therefore those child records will be
         * removed when PG is deleted, provided there
         * are no other foreign-key dependencies.
         */

        pgRepository.delete(pg);
    }
    
    private PGResponse mapToPGResponse(
            PG pg) {

        PGResponse response =
                new PGResponse();

        response.setId(
                pg.getId()
        );

        response.setPgName(
                pg.getPgName()
        );

        response.setOwnerName(
                pg.getOwnerName()
        );

        response.setAddress(
                pg.getAddress()
        );

        response.setCity(
                pg.getCity()
        );

        response.setState(
                pg.getState()
        );

        response.setPincode(
                pg.getPincode()
        );

        response.setGenderAllowed(
                pg.getGenderAllowed()
        );

        response.setTotalRooms(
                pg.getTotalRooms()
        );

        response.setAvailableRooms(
                pg.getAvailableRooms()
        );

        response.setRentPerMonth(
                pg.getRentPerMonth()
        );

        response.setDescription(
                pg.getDescription()
        );

        response.setStatus(
                pg.getStatus()
        );

        response.setVerificationStatus(
                pg.getVerificationStatus()
        );

        response.setCreatedAt(
                pg.getCreatedAt()
        );

        response.setUpdatedAt(
                pg.getUpdatedAt()
        );

        return response;
    }
    
	 // =====================================================
	 // ADMIN ROOM MANAGEMENT
	 // =====================================================
	
	 @Override
	 public List<RoomResponse> getAllRooms() {
	
	     return roomRepository.findAll()
	             .stream()
	             .map(this::mapToRoomResponse)
	             .collect(Collectors.toList());
	 }
	
	
	 @Override
	 public RoomResponse getRoomById(Long id) {
	
	     Room room = roomRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Room not found"));
	
	     return mapToRoomResponse(room);
	 }
	
	
	 @Override
	 public void deleteRoom(Long id) {
	
	     Room room = roomRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Room not found"));
	
	     roomRepository.delete(room);
	 }
	
	 private RoomResponse mapToRoomResponse(Room room) {
	
		    RoomResponse response = new RoomResponse();
	
		    response.setId(room.getId());
	
		    response.setRoomNumber(room.getRoomNumber());
	
		    response.setCapacity(room.getCapacity());
	
		    response.setAvailableBeds(room.getAvailableBeds());
	
		    response.setRent(room.getRent());
	
		    response.setAttachedBathroom(
		            room.isAttachedBathroom()
		    );
	
		    response.setAcAvailable(
		            room.isAcAvailable()
		    );
	
		    if (room.getPg() != null) {
	
		        response.setPgId(
		                room.getPg().getId()
		        );
	
		        response.setPgName(
		                room.getPg().getPgName()
		        );
		    }
	
		    return response;
	}

	 @Override
	 public List<BookingResponse> getAllBookings() {

	     return bookingRepository.findAll()
	             .stream()
	             .map(this::mapToBookingResponse)
	             .collect(Collectors.toList());
	 }
	 @Override
	 public BookingResponse getBookingById(Long id) {

	     Booking booking = bookingRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Booking not found"));

	     return mapToBookingResponse(booking);
	 }

	 @Override
	 public void cancelBooking(Long id) {

	     Booking booking = bookingRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Booking not found"));

	     booking.setStatus(com.app.enums.BookingStatus.CANCELLED);

	     bookingRepository.save(booking);
	 }

	 @Override
	 public void deleteBooking(Long id) {

	     if (!bookingRepository.existsById(id)) {

	         throw new RuntimeException("Booking not found");
	     }

	     bookingRepository.deleteById(id);
	 }
	 
	 private BookingResponse mapToBookingResponse(Booking booking) {

		    BookingResponse response = new BookingResponse();

		    response.setId(booking.getId());

		    // User
		    if (booking.getUser() != null) {

		        response.setUserId(
		                booking.getUser().getId()
		        );

		        response.setUserName(
		                booking.getUser().getFirstName()
		                + " "
		                + booking.getUser().getLastName()
		        );
		    }

		    // PG
		    if (booking.getPg() != null) {

		        response.setPgId(
		                booking.getPg().getId()
		        );

		        response.setPgName(
		                booking.getPg().getPgName()
		        );
		    }

		    // Room
		    if (booking.getRoom() != null) {

		        response.setRoomId(
		                booking.getRoom().getId()
		        );

		        response.setRoomNumber(
		                booking.getRoom().getRoomNumber()
		        );
		    }

		    response.setCheckInDate(
		            booking.getCheckInDate()
		    );

		    response.setCheckOutDate(
		            booking.getCheckOutDate()
		    );

		    response.setNumberOfBeds(
		            booking.getNumberOfBeds()
		    );

		    response.setTotalAmount(
		            booking.getTotalAmount()
		    );

		    response.setStatus(
		            booking.getStatus()
		    );

		    return response;
		}

	 @Override
	 public void refundPayment(Long id) {

	     System.out.println("========== REFUND ==========");
	     System.out.println("Refund Payment ID: " + id);

	     Payment payment = paymentRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException(
	                             "Payment not found with ID: " + id
	                     ));

	     System.out.println(
	             "Payment Status: " +
	             payment.getPaymentStatus()
	     );

	     if (payment.getPaymentStatus() == PaymentStatus.REFUNDED) {

	         throw new RuntimeException(
	                 "Payment is already refunded"
	         );
	     }

	     if (payment.getPaymentStatus() != PaymentStatus.SUCCESS) {

	         throw new RuntimeException(
	                 "Only SUCCESS payment can be refunded. Current status: "
	                 + payment.getPaymentStatus()
	         );
	     }

	     payment.setPaymentStatus(PaymentStatus.REFUNDED);

	     payment.setUpdatedAt(LocalDateTime.now());

	     paymentRepository.save(payment);

	     System.out.println(
	             "Payment refunded successfully: " + id
	     );
	 }
	 @Override
	 public List<PaymentResponse> getAllPayments() {

	     return paymentRepository.findAll()
	             .stream()
	             .map(this::mapToPaymentResponse)
	             .collect(Collectors.toList());
	 }

	 @Override
	 public PaymentResponse getPaymentById(Long id) {

	     Payment payment = paymentRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Payment not found"));

	     return mapToPaymentResponse(payment);
	 }
	 
		 
	 private PaymentResponse mapToPaymentResponse(
		        Payment payment) {

		    PaymentResponse response =
		            new PaymentResponse();

		    response.setId(payment.getId());

		    if (payment.getBooking() != null) {

		        response.setBookingId(
		                payment.getBooking().getId()
		        );
		    }

		    response.setAmount(
		            payment.getAmount()
		    );

		    response.setPaymentMethod(
		            payment.getPaymentMethod()
		    );

		    response.setPaymentStatus(
		            payment.getPaymentStatus()
		    );

		    response.setTransactionId(
		            payment.getTransactionId()
		    );

		    response.setPaymentDate(
		            payment.getPaymentDate()
		    );

		    return response;
		}

	 @Override
	 public List<ReviewResponse> getAllReviews() {

	     return reviewRepository.findAll()
	             .stream()
	             .map(this::mapToReviewResponse)
	             .toList();
	 }

	 @Override
	 public ReviewResponse getReviewById(Long id) {

	     Review review = reviewRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Review not found"));

	     return mapToReviewResponse(review);
	 }

	 @Override
	 public void deleteReview(Long id) {

	     Review review = reviewRepository.findById(id)
	             .orElseThrow(() ->
	                     new RuntimeException("Review not found"));

	     reviewRepository.delete(review);
	 }
	 
	 private ReviewResponse mapToReviewResponse(Review review) {

		    ReviewResponse response = new ReviewResponse();

		    response.setId(review.getId());

		    response.setUserId(
		            review.getUser().getId()
		    );

		    response.setUserName(
		            review.getUser().getFirstName()
		            + " "
		            + review.getUser().getLastName()
		    );

		    response.setPgId(
		            review.getPg().getId()
		    );

		    response.setPgName(
		            review.getPg().getPgName()
		    );

		    response.setRating(
		            review.getRating()
		    );

		    response.setComment(
		            review.getComment()
		    );

		    response.setCreatedAt(
		            review.getCreatedAt()
		    );

		    return response;
		}

}