package com.app.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dto.request.AddBookingRequest;
import com.app.dto.response.BookingResponse;
import com.app.entity.Booking;
import com.app.entity.PG;
import com.app.entity.Room;
import com.app.entity.User;
import com.app.enums.BookingStatus;
import com.app.enums.RoomStatus;
import com.app.repository.BookingRepository;
import com.app.repository.PGRepository;
import com.app.repository.RoomRepository;
import com.app.repository.UserRepository;
import com.app.service.BookingService;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final PGRepository pgRepository;
    private final RoomRepository roomRepository;

    public BookingServiceImpl(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            PGRepository pgRepository,
            RoomRepository roomRepository) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.pgRepository = pgRepository;
        this.roomRepository = roomRepository;
    }

    // =========================================================
    // CREATE BOOKING
    // =========================================================

    @Override
    public BookingResponse addBooking(AddBookingRequest request) {

        // -----------------------------------------------------
        // VALIDATION
        // -----------------------------------------------------

        if (request.getUserId() == null) {
            throw new RuntimeException("User ID is required");
        }

        if (request.getPgId() == null) {
            throw new RuntimeException("PG ID is required");
        }

        if (request.getRoomId() == null) {
            throw new RuntimeException("Room ID is required");
        }

        if (request.getNumberOfBeds() <= 0) {
            throw new RuntimeException(
                    "Number of beds must be greater than 0"
            );
        }

        // -----------------------------------------------------
        // GET USER
        // -----------------------------------------------------

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // -----------------------------------------------------
        // GET PG
        // -----------------------------------------------------

        PG pg = pgRepository
                .findById(request.getPgId())
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        // -----------------------------------------------------
        // GET ROOM
        // -----------------------------------------------------

        Room room = roomRepository
                .findById(request.getRoomId())
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        // -----------------------------------------------------
        // CHECK ROOM STATUS
        // -----------------------------------------------------

        if (room.getStatus() == RoomStatus.MAINTENANCE) {

            throw new RuntimeException(
                    "Room is currently under maintenance"
            );
        }

        // -----------------------------------------------------
        // CHECK AVAILABLE BEDS
        // -----------------------------------------------------

        int requestedBeds =
                request.getNumberOfBeds();

        int availableBeds =
                room.getAvailableBeds();

        if (availableBeds <= 0) {

            throw new RuntimeException(
                    "No beds are available in this room"
            );
        }

        if (requestedBeds > availableBeds) {

            throw new RuntimeException(
                    "Only "
                    + availableBeds
                    + " beds are available"
            );
        }

        // -----------------------------------------------------
        // CREATE BOOKING
        // -----------------------------------------------------

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setPg(pg);
        booking.setRoom(room);

        booking.setCheckInDate(
                request.getCheckInDate()
        );

        booking.setCheckOutDate(
                request.getCheckOutDate()
        );

        booking.setNumberOfBeds(
                requestedBeds
        );

        // -----------------------------------------------------
        // TOTAL AMOUNT
        // -----------------------------------------------------

        booking.setTotalAmount(
                requestedBeds * room.getRent()
        );

        // -----------------------------------------------------
        // BOOKING STATUS
        // -----------------------------------------------------

        booking.setStatus(
                BookingStatus.PENDING
        );

        booking.setCreatedAt(
                LocalDateTime.now()
        );

        booking.setUpdatedAt(
                LocalDateTime.now()
        );

        // =====================================================
        // DECREASE AVAILABLE BEDS
        // =====================================================

        int remainingBeds =
                availableBeds - requestedBeds;

        room.setAvailableBeds(
                remainingBeds
        );

        // =====================================================
        // ROOM STATUS
        // =====================================================

        if (remainingBeds == 0) {

            // No beds left
            room.setStatus(
                    RoomStatus.BOOKED
            );

        } else {

            // Beds are still available
            room.setStatus(
                    RoomStatus.AVAILABLE
            );
        }

        // Save room
        roomRepository.save(room);

        // Save booking
        Booking savedBooking =
                bookingRepository.save(booking);

        return mapToResponse(savedBooking);
    }


    // =========================================================
    // GET BOOKING BY ID
    // =========================================================

    @Override
    public BookingResponse getBookingById(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"
                                ));

        return mapToResponse(booking);
    }


    // =========================================================
    // GET ALL BOOKINGS
    // =========================================================

    @Override
    public List<BookingResponse> getAllBookings() {

        return bookingRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // GET BOOKINGS BY USER
    // =========================================================

    @Override
    public List<BookingResponse> getBookingsByUser(
            Long userId) {

        return bookingRepository
                .findByUser_Id(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // GET BOOKINGS BY PG
    // =========================================================

    @Override
    public List<BookingResponse> getBookingsByPG(
            Long pgId) {

        return bookingRepository
                .findByPg_Id(pgId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // UPDATE BOOKING
    // =========================================================

    @Override
    public BookingResponse updateBooking(
            Long id,
            AddBookingRequest request) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"
                                ));

        User user =
                userRepository.findById(
                        request.getUserId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        PG pg =
                pgRepository.findById(
                        request.getPgId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "PG not found"
                        ));

        Room room =
                roomRepository.findById(
                        request.getRoomId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Room not found"
                        ));

        booking.setUser(user);
        booking.setPg(pg);
        booking.setRoom(room);

        booking.setCheckInDate(
                request.getCheckInDate()
        );

        booking.setCheckOutDate(
                request.getCheckOutDate()
        );

        booking.setNumberOfBeds(
                request.getNumberOfBeds()
        );

        booking.setTotalAmount(
                request.getNumberOfBeds()
                        * room.getRent()
        );

        booking.setUpdatedAt(
                LocalDateTime.now()
        );

        Booking updatedBooking =
                bookingRepository.save(booking);

        return mapToResponse(updatedBooking);
    }


    // =========================================================
    // DELETE BOOKING
    // =========================================================

    @Override
    public void deleteBooking(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"
                                ));

        bookingRepository.delete(booking);
    }


    // =========================================================
    // GET BOOKINGS BY OWNER
    // =========================================================

    @Override
    public List<BookingResponse> getBookingsByOwner(
            Long ownerId) {

        return bookingRepository
                .findByPg_Owner_Id(ownerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // APPROVE BOOKING
    // =========================================================

    @Override
    public BookingResponse approveBooking(
            Long bookingId) {

        Booking booking =
                bookingRepository.findById(bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"
                                ));

        // Already rejected
        if (booking.getStatus()
                == BookingStatus.REJECTED) {

            throw new RuntimeException(
                    "Rejected booking cannot be approved"
            );
        }

        // Already approved
        if (booking.getStatus()
                == BookingStatus.APPROVED) {

            throw new RuntimeException(
                    "Booking is already approved"
            );
        }

        Room room =
                booking.getRoom();

        if (room == null) {

            throw new RuntimeException(
                    "Room not found for booking"
            );
        }

        // -----------------------------------------------------
        // DO NOT ADD BEDS HERE
        // -----------------------------------------------------
        //
        // Beds were already decreased when booking was created.
        //
        // Example:
        // 5 beds -> user books 2 -> 3 beds
        //
        // Approve:
        // 3 beds remain
        //
        // -----------------------------------------------------

        if (room.getAvailableBeds() > 0) {

            room.setStatus(
                    RoomStatus.AVAILABLE
            );

        } else {

            room.setStatus(
                    RoomStatus.BOOKED
            );
        }

        roomRepository.save(room);

        // -----------------------------------------------------
        // APPROVE BOOKING
        // -----------------------------------------------------

        booking.setStatus(
                BookingStatus.APPROVED
        );

        booking.setUpdatedAt(
                LocalDateTime.now()
        );

        Booking updated =
                bookingRepository.save(booking);

        return mapToResponse(updated);
    }


    // =========================================================
    // REJECT BOOKING
    // =========================================================

    @Override
    public BookingResponse rejectBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        if (booking.getStatus() == BookingStatus.REJECTED) {
            throw new RuntimeException("Booking is already rejected");
        }

        if (booking.getStatus() == BookingStatus.APPROVED) {
            throw new RuntimeException(
                    "Approved booking cannot be rejected"
            );
        }

        Room room = booking.getRoom();

        if (room != null) {

            int currentAvailableBeds =
                    room.getAvailableBeds();

            int bookedBeds =
                    booking.getNumberOfBeds();

            int newAvailableBeds =
                    currentAvailableBeds + bookedBeds;

            // Don't exceed room capacity
            if (newAvailableBeds > room.getCapacity()) {
                newAvailableBeds = room.getCapacity();
            }

            room.setAvailableBeds(newAvailableBeds);

            if (newAvailableBeds > 0) {
                room.setStatus(RoomStatus.AVAILABLE);
            } else {
                room.setStatus(RoomStatus.BOOKED);
            }

            roomRepository.save(room);
        }

        booking.setStatus(BookingStatus.REJECTED);
        booking.setUpdatedAt(LocalDateTime.now());

        Booking updated =
                bookingRepository.save(booking);

        return mapToResponse(updated);
    }

    // =========================================================
    // MAP BOOKING TO RESPONSE
    // =========================================================

    private BookingResponse mapToResponse(
            Booking booking) {

        BookingResponse response =
                new BookingResponse();

        response.setId(
                booking.getId()
        );

        if (booking.getUser() != null) {

            response.setUserName(
                    booking.getUser().getFirstName()
                            + " "
                            + booking.getUser().getLastName()
            );
        }

        if (booking.getPg() != null) {

            response.setPgName(
                    booking.getPg().getPgName()
            );
        }

        if (booking.getRoom() != null) {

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
}