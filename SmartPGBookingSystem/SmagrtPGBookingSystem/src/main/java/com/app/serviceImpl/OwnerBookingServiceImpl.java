package com.app.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.dto.response.OwnerBookingResponses;
import com.app.entity.Booking;
import com.app.enums.BookingStatus;
import com.app.repository.BookingRepository;
import com.app.service.OwnerBookingService;

@Service
public class OwnerBookingServiceImpl implements OwnerBookingService {

    private final BookingRepository bookingRepository;

    public OwnerBookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<OwnerBookingResponses> getOwnerBookings(Long ownerId) {

        return bookingRepository.findByPg_Owner_Id(ownerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void approveBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking Not Found"));

        booking.setStatus(BookingStatus.APPROVED);

        bookingRepository.save(booking);
    }

    @Override
    public void rejectBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking Not Found"));

        booking.setStatus(BookingStatus.REJECTED);

        bookingRepository.save(booking);
    }

    private OwnerBookingResponses mapToResponse(Booking booking) {

        OwnerBookingResponses response = new OwnerBookingResponses();

        response.setBookingId(booking.getId());

        response.setUserName(
                booking.getUser().getFirstName() + " " +
                booking.getUser().getLastName());

        response.setPgName(booking.getPg().getPgName());

        response.setRoomName(booking.getRoom().getRoomNumber());

        response.setCheckInDate(booking.getCheckInDate());

        response.setCheckOutDate(booking.getCheckOutDate());

        response.setNumberOfBeds(booking.getNumberOfBeds());

        response.setTotalAmount(booking.getTotalAmount());

        response.setStatus(booking.getStatus());

        return response;
    }
}