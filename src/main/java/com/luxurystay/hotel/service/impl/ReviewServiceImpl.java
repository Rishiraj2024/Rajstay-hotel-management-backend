package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.ReviewDTO;
import com.luxurystay.hotel.entity.Review;
import com.luxurystay.hotel.entity.Room;
import com.luxurystay.hotel.entity.User;
import com.luxurystay.hotel.exception.ResourceNotFoundException;
import com.luxurystay.hotel.repository.ReviewRepository;
import com.luxurystay.hotel.repository.RoomRepository;
import com.luxurystay.hotel.repository.UserRepository;
import com.luxurystay.hotel.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDTO> getRoomReviews(UUID roomId) {
        if (!roomRepository.existsById(roomId)) {
            throw new ResourceNotFoundException("Room not found with id: " + roomId);
        }
        return reviewRepository.findByRoomId(roomId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ReviewDTO addReview(UUID userId, ReviewDTO reviewDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Room room = roomRepository.findById(reviewDTO.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + reviewDTO.getRoomId()));

        Review review = new Review();
        review.setUser(user);
        review.setRoom(room);
        review.setRating(reviewDTO.getRating());
        review.setComment(reviewDTO.getComment());
        review.setIsApproved(true);

        return mapToDTO(reviewRepository.save(review));
    }

    @Override
    @Transactional
    public void deleteReview(Integer id, UUID userId) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));

        if (!review.getUser().getId().equals(userId)) {
            throw new ResourceNotFoundException("You are not authorized to delete this review");
        }

        reviewRepository.deleteById(id);
    }

    private ReviewDTO mapToDTO(Review review) {
        ReviewDTO dto = new ReviewDTO();
        dto.setId(review.getId());
        dto.setRoomId(review.getRoom() != null ? review.getRoom().getId() : null);
        dto.setRoomTitle(review.getRoom() != null ? review.getRoom().getTitle() : null);
        dto.setUserId(review.getUser() != null ? review.getUser().getId() : null);
        dto.setUserName(review.getUser() != null ? (review.getUser().getFirstName() + " " + review.getUser().getLastName()) : "Anonymous");
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setCreatedAt(review.getCreatedAt());
        return dto;
    }
}
