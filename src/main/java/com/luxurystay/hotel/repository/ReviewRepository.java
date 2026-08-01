package com.luxurystay.hotel.repository;

import com.luxurystay.hotel.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {
    List<Review> findByRoomId(UUID roomId);
    List<Review> findByRoom_IdAndIsApprovedTrue(UUID roomId);
    List<Review> findByIsApprovedTrue();
}
