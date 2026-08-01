package com.luxurystay.hotel.repository;

import com.luxurystay.hotel.entity.RoomImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoomImageRepository extends JpaRepository<RoomImage, Integer> {
    List<RoomImage> findByRoomId(UUID roomId);
    List<RoomImage> findByRoom_Id(UUID roomId);
}
