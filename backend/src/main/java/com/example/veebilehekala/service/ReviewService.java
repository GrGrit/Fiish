package com.example.veebilehekala.service;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import com.example.veebilehekala.controller.review.ReviewDto;
import com.example.veebilehekala.controller.review.ReviewResponseDto;
import com.example.veebilehekala.entity.Customer;
import com.example.veebilehekala.entity.Review;
import com.example.veebilehekala.entity.ShopItem;
import com.example.veebilehekala.exception.ApplicationException;
import com.example.veebilehekala.mapper.ReviewMapper;
import com.example.veebilehekala.repository.ReviewRepository;
import com.example.veebilehekala.repository.ShopItemRepository;
import com.example.veebilehekala.repository.SignInRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReviewService {
    private final ReviewMapper reviewMapper;
    private final ReviewRepository reviewRepository;
    private final SignInRepository signInRepository;
    private final ShopItemRepository shopItemRepository;

    public ReviewResponseDto createReview(ReviewDto request) {

        // 1. Check for duplicates (one review per customer per product)
        Optional<Review> exists = reviewRepository
                .findByCustomerNameAndShopItemId(request.getCustomerName(), request.getShopItemId());

        if (exists.isPresent()) {
            throw new ApplicationException("Customer already reviewed this product", 409);
        }

        // 2. Load referenced entities
        Customer customer = signInRepository.findByUsernameIgnoreCase(request.getCustomerName())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        ShopItem shopItem = shopItemRepository.findById(request.getShopItemId())
                .orElseThrow(() -> new RuntimeException("Shop item not found"));

        Review review = new Review();
        review.setCustomer(customer);
        review.setShopItem(shopItem);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        reviewRepository.save(review);
        log.info("Review created: {} by customer: {}", review.getId(), customer.getName());
        return reviewMapper.mapToDTO(review);
    }

    public List<ReviewResponseDto> getAllReviews() {
        return reviewRepository.findAll().stream()
                .map(reviewGet -> new ReviewResponseDto(reviewGet.getId(), reviewGet.getCustomer().getName(),
                        reviewGet.getShopItem().getId(), reviewGet.getShopItem().getName(), reviewGet.getRating(),
                        reviewGet.getComment(), reviewGet.getCreatedAt()))
                .toList();
    }

    public double getReviewAvgByShopItem(Integer shopItemId) {
        return reviewRepository.findAverageRatingByShopItemId(shopItemId);
    }

    public long getCountByShopItem(Integer shopItemId) {
        return reviewRepository.countByShopItemId(shopItemId);
    }


    public List<ReviewResponseDto> getReviewsByShopItem(Integer shopItemId) {
        return reviewRepository.findByShopItemId(shopItemId)
                .stream()
                .map(reviewMapper::mapToDTO)
                .toList();
    }

    public void deleteReview(Integer id) {
        if (!reviewRepository.existsById(id)) {
            throw new ApplicationException("Review not found", 404);
        }
        reviewRepository.deleteById(id);
        log.info("Review deleted: {}", id);
    }

    public List<ReviewResponseDto> getReviewsByCustomerName(String username) {
        return reviewRepository
                .findByCustomer_NameIgnoreCase(username)
                .stream()
                .map(reviewMapper::mapToDTO)
                .toList();
    }

    public ReviewResponseDto getUserReview(String username, Integer shopItemId) {
        return reviewRepository
                .findByCustomerNameAndShopItemId(username, shopItemId)
                .map(reviewMapper::mapToDTO)
                .orElse(null);
    }

    public ReviewResponseDto updateReview(
            Integer reviewId,
            ReviewDto request,
            String username
    ) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new EntityNotFoundException("Review not found"));

        if (!review.getCustomer().getName().equalsIgnoreCase(username)) {
            throw new ApplicationException("You cannot edit this review", 403);
        }

        review.setRating(request.getRating());
        review.setComment(request.getComment());

        reviewRepository.save(review);
        return reviewMapper.mapToDTO(review);
    }


}
