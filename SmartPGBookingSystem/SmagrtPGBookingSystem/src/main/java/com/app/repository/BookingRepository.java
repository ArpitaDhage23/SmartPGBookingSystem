package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser_Id(Long userId);

    List<Booking> findByPg_Id(Long pgId);

    List<Booking> findByRoom_Id(Long roomId);

    long countByUser_Id(Long userId);

    List<Booking> findByPg_Owner_Id(Long ownerId);

	long countByPg_Owner_Id(Long ownerId);
	
	@Query("""
			SELECT COALESCE(SUM(b.totalAmount),0)
			FROM Booking b
			WHERE b.pg.owner.id = :ownerId
			AND b.status = com.app.enums.BookingStatus.APPROVED
			""")
			Double getTotalRevenue(Long ownerId);

}