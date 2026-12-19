package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.entity.Room;
import com.app.enums.RoomStatus;

public interface RoomRepository extends JpaRepository<Room, Long> {

    // =====================================================
    // ALL ROOMS OF A PG
    // =====================================================

    List<Room> findByPg_Id(Long pgId);

    // =====================================================
    // ROOMS HAVING AVAILABLE BEDS
    // =====================================================

    List<Room> findByAvailableBedsGreaterThan(int availableBeds);

    // =====================================================
    // AVAILABLE ROOMS OF PARTICULAR PG
    // =====================================================

    List<Room> findByPg_IdAndAvailableBedsGreaterThan(
            Long pgId,
            int availableBeds
    );

    // =====================================================
    // COUNT ROOMS OF OWNER
    // =====================================================

    long countByPg_Owner_Id(Long ownerId);

    // =====================================================
    // ROOM WITH IMAGES + PG
    // =====================================================

    @Query("""
        SELECT DISTINCT r
        FROM Room r
        LEFT JOIN FETCH r.images
        LEFT JOIN FETCH r.pg
        WHERE r.id = :id
    """)
    Optional<Room> findRoomWithImages(
            @Param("id") Long id
    );

    // =====================================================
    // BY STATUS
    // =====================================================

    List<Room> findByStatus(RoomStatus status);

    List<Room> findByPg_IdAndStatus(
            Long pgId,
            RoomStatus status
    );

    // =====================================================
    // AVAILABLE ROOMS BY PG + STATUS + BEDS
    // =====================================================

    List<Room> findByPg_IdAndStatusAndAvailableBedsGreaterThan(
            Long pgId,
            RoomStatus status,
            int availableBeds
    );

    // =====================================================
    // ALL AVAILABLE ROOMS + IMAGES + PG
    // =====================================================

    @Query("""
        SELECT DISTINCT r
        FROM Room r
        LEFT JOIN FETCH r.images
        LEFT JOIN FETCH r.pg
        WHERE r.status = com.app.enums.RoomStatus.AVAILABLE
        AND r.availableBeds > 0
    """)
    List<Room> findAvailableRoomsWithImages();

    // =====================================================
    // AVAILABLE ROOMS OF ONE PG + IMAGES + PG
    // =====================================================

    @Query("""
        SELECT DISTINCT r
        FROM Room r
        LEFT JOIN FETCH r.images
        LEFT JOIN FETCH r.pg
        WHERE r.pg.id = :pgId
        AND r.status = com.app.enums.RoomStatus.AVAILABLE
        AND r.availableBeds > 0
    """)
    List<Room> findAvailableRoomsWithImagesByPG(
            @Param("pgId") Long pgId
    );
}