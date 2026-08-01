package com.luxurystay.hotel.controller;

import com.luxurystay.hotel.dto.ApiResponse;
import com.luxurystay.hotel.dto.ReviewDTO;
import com.luxurystay.hotel.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/public/reviews/room/{roomId}")
    public ResponseEntity<ApiResponse<List<ReviewDTO>>> getRoomReviews(@PathVariable UUID roomId) {
        List<ReviewDTO> reviews = reviewService.getRoomReviews(roomId);
        return ResponseEntity.ok(ApiResponse.success("Reviews fetched successfully", reviews));
    }

    @PostMapping("/customer/reviews")
    public ResponseEntity<ApiResponse<ReviewDTO>> addReview(@RequestParam UUID userId, @RequestBody ReviewDTO reviewDTO) {
        ReviewDTO created = reviewService.addReview(userId, reviewDTO);
        return ResponseEntity.ok(ApiResponse.success("Review added successfully", created));
    }

    @DeleteMapping("/customer/reviews/{id}")
    public ResponseEntity<ApiResponse<String>> deleteReview(@PathVariable Integer id, @RequestParam UUID userId) {
        reviewService.deleteReview(id, userId);
        return ResponseEntity.ok(ApiResponse.success("Review deleted successfully"));
    }
}
