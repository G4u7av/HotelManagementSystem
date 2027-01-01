package com.hotelmanagment.hotel.reviews.service;

import com.hotelmanagment.hotel.exception.BadRequestException;
import com.hotelmanagment.hotel.exception.ResourceNotFoundException;
import com.hotelmanagment.hotel.hotel.entity.Hotels;
import com.hotelmanagment.hotel.hotel.repo.HotelRepository;
import com.hotelmanagment.hotel.reviews.dto.ReviewAddRequestDto;
import com.hotelmanagment.hotel.reviews.dto.ReviewAddResponseDto;
import com.hotelmanagment.hotel.reviews.dto.ReviewGetResponseDto;
import com.hotelmanagment.hotel.reviews.entity.Reviews;
import com.hotelmanagment.hotel.reviews.repo.ReviewsRepo;
import com.hotelmanagment.hotel.user.entity.Users;
import com.hotelmanagment.hotel.user.repo.UserRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

/** ReviewService */
@Service
public class ReviewService {

  private final HotelRepository hotelRepository;
  private final UserRepository userRepository;
  private final ReviewsRepo reviewsRepo;

  public ReviewService(
      HotelRepository hotelRepository, UserRepository userRepository, ReviewsRepo reviewsRepo) {
    this.hotelRepository = hotelRepository;
    this.userRepository = userRepository;
    this.reviewsRepo = reviewsRepo;
  }

  public ReviewAddResponseDto addReview(ReviewAddRequestDto data, UUID hotelId, UUID userId) {
    Users users =
        userRepository
            .findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User does not exist"));

    Hotels hotels =
        hotelRepository
            .findById(hotelId)
            .orElseThrow(() -> new ResourceNotFoundException("Hotel does not exist"));

    Reviews reviews =
        Reviews.builder()
            .user(users)
            .hotels(hotels)
            .rating(data.rating())
            .comment(data.comment())
            .build();

    Reviews savedReview = reviewsRepo.save(reviews);

    return ReviewAddResponseDto.builder()
        .comment(data.comment())
        .id(savedReview.getId())
        .rating(data.rating())
        .build();
  }

  public ReviewGetResponseDto getReviews(UUID hotelId) {

    List<Reviews> reviews = reviewsRepo.findByHotels_Id(hotelId);

    return ReviewGetResponseDto.builder()
        .reviews(
            reviews.stream()
                .map(d ->
                    ReviewAddResponseDto.builder()
                        .comment(d.getComment())
                        .rating(d.getRating())
                        .id(d.getId())
                        .build())
                .toList())
        .build();
  }

  public ReviewAddResponseDto updateReview(ReviewAddRequestDto data, UUID userId, UUID reviewId) {

    Reviews review =
        reviewsRepo
            .findByIdAndUser_Id(reviewId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Reviews does not exist"));

    if (data.comment() != null) {
      review.setComment(data.comment());
    }

    if (data.rating() != null) {
      review.setRating(data.rating());
    }

    Reviews updateReview = reviewsRepo.save(review);

    return ReviewAddResponseDto.builder()
        .comment(updateReview.getComment())
        .rating(updateReview.getRating())
        .id(updateReview.getId())
        .build();
  }

  @Transactional
  public void deleteReview(UUID reviewId, UUID userId) {
    long deletedCount = reviewsRepo.deleteByIdAndUser_id(reviewId, userId);
    if (deletedCount == 0) {
      throw new BadRequestException("Task not found or access denied");
    }
  }
}
