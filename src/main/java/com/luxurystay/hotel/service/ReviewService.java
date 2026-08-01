package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.ReviewDTO;

import java.util.List;
import java.util.UUID;

public interface ReviewService {
    List<ReviewDTO> getRoomReviews(UUID roomId);
    ReviewDTO addReview(UUID userId, ReviewDTO reviewDTO);
    void deleteReview(Integer id, UUID userId);
}
