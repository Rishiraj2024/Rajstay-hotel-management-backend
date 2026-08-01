package com.luxurystay.hotel.repository;

import com.luxurystay.hotel.entity.Room;
import com.luxurystay.hotel.entity.RoomStatus;
import com.luxurystay.hotel.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoomRepository extends JpaRepository<Room, UUID>, JpaSpecificationExecutor<Room> {
    Optional<Room> findByRoomNumber(String roomNumber);
    List<Room> findByStatus(RoomStatus status);
    List<Room> findByRoomType(RoomType roomType);

    @Query("SELECT r FROM Room r WHERE r.status = 'AVAILABLE' AND r.capacity >= :guests AND r.id NOT IN (" +
           "SELECT b.room.id FROM Booking b WHERE b.status NOT IN ('CANCELLED', 'REJECTED') AND " +
           "((b.checkInDate < :checkOutDate) AND (b.checkOutDate > :checkInDate)))")
    List<Room> findAvailableRoomsForDates(
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            @Param("guests") Integer guests
    );

    long countByStatus(RoomStatus status);
}
