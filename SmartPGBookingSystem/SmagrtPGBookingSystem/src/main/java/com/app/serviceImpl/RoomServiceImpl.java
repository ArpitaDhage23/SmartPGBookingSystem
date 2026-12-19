package com.app.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.dto.request.AddRoomRequest;
import com.app.dto.response.RoomResponse;
import com.app.entity.PG;
import com.app.entity.Room;
import com.app.enums.RoomStatus;
import com.app.repository.PGRepository;
import com.app.repository.RoomRepository;
import com.app.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final PGRepository pgRepository;

    public RoomServiceImpl(
            RoomRepository roomRepository,
            PGRepository pgRepository) {

        this.roomRepository = roomRepository;
        this.pgRepository = pgRepository;
    }

    // =====================================================
    // ADD ROOM
    // =====================================================

    @Override
    public RoomResponse addRoom(AddRoomRequest request) {

        PG pg = pgRepository.findById(request.getPgId())
                .orElseThrow(() ->
                        new RuntimeException("PG Not Found")
                );

        Room room = new Room();

        room.setRoomNumber(
                request.getRoomNumber()
        );

        room.setCapacity(
                request.getCapacity()
        );

        room.setAvailableBeds(
                request.getAvailableBeds()
        );

        room.setRent(
                request.getRent()
        );

        room.setAttachedBathroom(
                request.isAttachedBathroom()
        );

        room.setAcAvailable(
                request.isAcAvailable()
        );

        // =================================================
        // ROOM STATUS
        // =================================================

        if (request.getAvailableBeds() > 0) {

            room.setStatus(
                    RoomStatus.AVAILABLE
            );

        } else {

            room.setStatus(
                    RoomStatus.UNAVAILABLE
            );
        }

        room.setCreatedAt(
                LocalDateTime.now()
        );

        room.setUpdatedAt(
                LocalDateTime.now()
        );

        room.setPg(pg);

        System.out.println(
                "PG ID: " + request.getPgId()
        );

        System.out.println(
                "PG Name: " + pg.getPgName()
        );

        Room savedRoom =
                roomRepository.save(room);

        return mapToResponse(savedRoom);
    }

    // =====================================================
    // GET ROOM BY ID
    // =====================================================

    @Override
    public RoomResponse getRoomById(Long id) {

        Room room =
                roomRepository
                        .findRoomWithImages(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Room not found"
                                )
                        );

        return mapToResponse(room);
    }

    // =====================================================
    // GET ALL ROOMS
    // =====================================================

    @Override
    public List<RoomResponse> getAllRooms() {

        return roomRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // GET ALL ROOMS OF ONE PG
    // =====================================================

    @Override
    public List<RoomResponse> getRoomsByPG(
            Long pgId) {

        return roomRepository
                .findByPg_Id(pgId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // UPDATE ROOM
    // =====================================================

    @Override
    public RoomResponse updateRoom(
            Long id,
            AddRoomRequest request) {

        Room room =
                roomRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Room not found"
                                )
                        );

        PG pg =
                pgRepository.findById(
                        request.getPgId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "PG not found"
                        )
                );

        room.setRoomNumber(
                request.getRoomNumber()
        );

        room.setCapacity(
                request.getCapacity()
        );

        room.setAvailableBeds(
                request.getAvailableBeds()
        );

        room.setRent(
                request.getRent()
        );

        room.setAttachedBathroom(
                request.isAttachedBathroom()
        );

        room.setAcAvailable(
                request.isAcAvailable()
        );

        // =================================================
        // UPDATE STATUS BASED ON AVAILABLE BEDS
        // =================================================

        if (request.getAvailableBeds() > 0) {

            room.setStatus(
                    RoomStatus.AVAILABLE
            );

        } else {

            room.setStatus(
                    RoomStatus.UNAVAILABLE
            );
        }

        room.setPg(pg);

        room.setUpdatedAt(
                LocalDateTime.now()
        );

        Room updated =
                roomRepository.save(room);

        return mapToResponse(updated);
    }

    // =====================================================
    // DELETE ROOM
    // =====================================================

    @Override
    public void deleteRoom(Long id) {

        Room room =
                roomRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Room not found"
                                )
                        );

        roomRepository.delete(room);
    }

    // =====================================================
    // GET ALL AVAILABLE ROOMS
    // =====================================================

    @Override
    public List<RoomResponse> getAvailableRooms() {

        return roomRepository
                .findAvailableRoomsWithImages()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // GET AVAILABLE ROOMS OF ONE PG
    // =====================================================

    @Override
    public List<RoomResponse> getAvailableRoomsByPG(
            Long pgId) {

        return roomRepository
                .findAvailableRoomsWithImagesByPG(
                        pgId
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================================
    // MAP ROOM -> ROOM RESPONSE
    // =====================================================

    private RoomResponse mapToResponse(
            Room room) {

        RoomResponse response =
                new RoomResponse();

        // =================================================
        // ROOM DETAILS
        // =================================================

        response.setId(
                room.getId()
        );

        response.setRoomNumber(
                room.getRoomNumber()
        );

        response.setCapacity(
                room.getCapacity()
        );

        response.setAvailableBeds(
                room.getAvailableBeds()
        );

        response.setRent(
                room.getRent()
        );

        response.setAttachedBathroom(
                room.isAttachedBathroom()
        );

        response.setAcAvailable(
                room.isAcAvailable()
        );

        // =================================================
        // PG DETAILS
        // =================================================

        if (room.getPg() != null) {

            response.setPgId(
                    room.getPg().getId()
            );

            response.setPgName(
                    room.getPg().getPgName()
            );
        }

        // =================================================
        // ROOM IMAGES
        // =================================================

        if (room.getImages() != null) {

            response.setImageUrls(
                    room.getImages()
                            .stream()
                            .map(image ->
                                    image.getImageUrl()
                            )
                            .toList()
            );

        } else {

            response.setImageUrls(
                    List.of()
            );
        }

        return response;
    }
}