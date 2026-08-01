package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.RoomDTO;
import com.luxurystay.hotel.dto.RoomSearchDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface RoomService {
    List<RoomDTO> getAllRooms();
    List<RoomDTO> getFeaturedRooms();
    RoomDTO getRoomById(UUID id);
    Page<RoomDTO> searchRooms(RoomSearchDTO searchDTO);
    RoomDTO createRoom(RoomDTO roomDTO);
    RoomDTO updateRoom(UUID id, RoomDTO roomDTO);
    void deleteRoom(UUID id);
    RoomDTO updateRoomStatus(UUID id, String status);
    RoomDTO updateHousekeepingStatus(UUID id, String housekeepingStatus);
    RoomDTO addRoomImages(UUID roomId, List<String> imagePaths);
}
