package com.app.serviceImpl;

import org.springframework.stereotype.Service;

import com.app.dto.response.OwnerDashboardResponse;
import com.app.repository.BookingRepository;
import com.app.repository.PGRepository;
import com.app.repository.RoomRepository;
import com.app.service.OwnerDashboardService;

@Service
public class OwnerDashboardServiceImpl implements OwnerDashboardService {

    private final PGRepository pgRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public OwnerDashboardServiceImpl(
            PGRepository pgRepository,
            RoomRepository roomRepository,
            BookingRepository bookingRepository) {

        this.pgRepository = pgRepository;
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public OwnerDashboardResponse getDashboard(Long ownerId) {

        OwnerDashboardResponse response = new OwnerDashboardResponse();

        response.setTotalPGs(
                pgRepository.countByOwner_Id(ownerId));

        response.setTotalRooms(
                roomRepository.countByPg_Owner_Id(ownerId));

        response.setTotalBookings(
                bookingRepository.countByPg_Owner_Id(ownerId));

        Double revenue = bookingRepository.getTotalRevenue(ownerId);

        response.setTotalRevenue(
                revenue == null ? 0 : revenue);

        return response;
    }
}