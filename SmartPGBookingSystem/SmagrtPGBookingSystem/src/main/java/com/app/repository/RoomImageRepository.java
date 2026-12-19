package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Room;
import com.app.entity.RoomImage;
import com.app.enums.RoomStatus;

public interface RoomImageRepository
        extends JpaRepository<RoomImage, Long> {

    List<RoomImage> findByRoom_Id(Long roomId);
    

}