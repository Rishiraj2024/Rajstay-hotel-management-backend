package com.luxurystay.hotel.controller;

import com.luxurystay.hotel.dto.ApiResponse;
import com.luxurystay.hotel.dto.RoomDTO;
import com.luxurystay.hotel.dto.RoomSearchDTO;
import com.luxurystay.hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping("/public/rooms")
    public ResponseEntity<ApiResponse<List<RoomDTO>>> getAllRooms() {
        List<RoomDTO> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(ApiResponse.success("Rooms fetched successfully", rooms));
    }

    @GetMapping("/public/rooms/featured")
    public ResponseEntity<ApiResponse<List<RoomDTO>>> getFeaturedRooms() {
        List<RoomDTO> rooms = roomService.getFeaturedRooms();
        return ResponseEntity.ok(ApiResponse.success("Featured rooms fetched successfully", rooms));
    }

    @GetMapping("/public/rooms/{id}")
    public ResponseEntity<ApiResponse<RoomDTO>> getRoomById(@PathVariable UUID id) {
        RoomDTO room = roomService.getRoomById(id);
        return ResponseEntity.ok(ApiResponse.success("Room fetched successfully", room));
    }

    @PostMapping("/public/rooms/search")
    public ResponseEntity<ApiResponse<Page<RoomDTO>>> searchRooms(@RequestBody RoomSearchDTO searchDTO) {
        Page<RoomDTO> rooms = roomService.searchRooms(searchDTO);
        return ResponseEntity.ok(ApiResponse.success("Rooms searched successfully", rooms));
    }

    @PostMapping("/admin/rooms")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RoomDTO>> createRoom(@RequestBody RoomDTO roomDTO) {
        RoomDTO created = roomService.createRoom(roomDTO);
        return ResponseEntity.ok(ApiResponse.success("Room created successfully", created));
    }

    @PutMapping("/admin/rooms/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RoomDTO>> updateRoom(@PathVariable UUID id, @RequestBody RoomDTO roomDTO) {
        RoomDTO updated = roomService.updateRoom(id, roomDTO);
        return ResponseEntity.ok(ApiResponse.success("Room updated successfully", updated));
    }

    @DeleteMapping("/admin/rooms/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteRoom(@PathVariable UUID id) {
        roomService.deleteRoom(id);
        return ResponseEntity.ok(ApiResponse.success("Room deleted successfully"));
    }

    @PatchMapping("/staff/rooms/{id}/status")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<RoomDTO>> updateRoomStatus(@PathVariable UUID id, @RequestParam String status) {
        RoomDTO updated = roomService.updateRoomStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Room status updated successfully", updated));
    }

    @PatchMapping("/staff/rooms/{id}/housekeeping")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<RoomDTO>> updateHousekeepingStatus(@PathVariable UUID id, @RequestParam String status) {
        RoomDTO updated = roomService.updateHousekeepingStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Housekeeping status updated successfully", updated));
    }
}
