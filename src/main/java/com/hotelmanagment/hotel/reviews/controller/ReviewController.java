package com.hotelmanagment.hotel.reviews.controller;

import com.hotelmanagment.hotel.common.ApiResponse;
import com.hotelmanagment.hotel.reviews.dto.ReviewAddRequestDto;
import com.hotelmanagment.hotel.reviews.dto.ReviewAddResponseDto;
import com.hotelmanagment.hotel.reviews.dto.ReviewGetResponseDto;
import com.hotelmanagment.hotel.reviews.service.ReviewService;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** ReviewController */
@RestController
@RequestMapping("/api/v1/hotels")
public class ReviewController {

  private final ReviewService reviewService;

  public ReviewController(ReviewService reviewService) {
    this.reviewService = reviewService;
  }

  @PostMapping("/{hotelId}/reviews")
  public ResponseEntity<ApiResponse<ReviewAddResponseDto>> addReviews(
      @RequestBody ReviewAddRequestDto entity,
      @PathVariable UUID hotelId,
      @RequestParam UUID userId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                reviewService.addReview(entity, hotelId, userId), "Review added successfully"));
  }

  @GetMapping("/{hotelId}/reviews")
  public ResponseEntity<ApiResponse<ReviewGetResponseDto>> getReviews(@PathVariable UUID hotelId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(reviewService.getReviews(hotelId), "Reviews fetched successfully"));
  }

  @PatchMapping("/reviews/{reviewId}")
  public ResponseEntity<ApiResponse<ReviewAddResponseDto>> updateReview(
      @PathVariable UUID reviewId,
      @RequestBody ReviewAddRequestDto data,
      @RequestParam UUID userId) {

    return ResponseEntity.status(200)
        .body(
            ApiResponse.success(
                reviewService.updateReview(data, userId, reviewId), "Review updated successfully"));
  }

  @DeleteMapping("/reviews/{reviewId}")
  public ResponseEntity<ApiResponse<String>> dateleReview(
      @PathVariable UUID reviewId, @RequestParam UUID userId) {
    reviewService.deleteReview(reviewId, userId);
    return ResponseEntity.status(HttpStatus.NO_CONTENT)
        .body(ApiResponse.success("NO CONTENT", "successfully deleted"));
  }
}
