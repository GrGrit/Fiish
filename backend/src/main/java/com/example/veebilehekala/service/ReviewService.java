package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.review.ReviewDto;
import com.example.veebilehekala.controller.review.ReviewResponseDto;
import com.example.veebilehekala.controller.shopItem.ShopItemResponseDto;
import com.example.veebilehekala.entity.Customer;
import com.example.veebilehekala.entity.Review;
import com.example.veebilehekala.entity.ShopItem;
import com.example.veebilehekala.mapper.ReviewMapper;
import com.example.veebilehekala.repository.ReviewRepository;
import com.example.veebilehekala.repository.ShopItemRepository;
import com.example.veebilehekala.repository.SignInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewMapper reviewMapper;
    private final ReviewRepository reviewRepository;
    private final SignInRepository signInRepository;
    private final ShopItemRepository shopItemRepository;


    public ReviewResponseDto createReview(ReviewDto request) {

        // 1. Check for duplicates (one review per customer per product)
        boolean exists = reviewRepository
                .existsByCustomerNameAndShopItemId(request.getCustomerName(), request.getShopItemId());

        if (exists) {
            throw new RuntimeException("Customer already reviewed this product");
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

        return reviewMapper.mapToDTO(review);
    }

    public List<ReviewResponseDto> getAllReviews() {
        return reviewRepository.findAll().stream()
                .map(reviewGet -> new ReviewResponseDto(reviewGet.getId()
                        , reviewGet.getCustomer().getName()
                        , reviewGet.getShopItem().getId()
                        , reviewGet.getShopItem().getName()
                        , reviewGet.getRating()
                        , reviewGet.getComment()
                        , reviewGet.getCreatedAt()))
                .toList();
    }

    public List<ReviewResponseDto> getReviewsByShopItem(Integer shopItemId) {
        return reviewRepository.findByShopItemId(shopItemId)
                .stream()
                .map(reviewMapper::mapToDTO)
                .toList();
    }

    public void deleteReview(Integer id) {
        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Review not found"); // or custom exception
        }
        reviewRepository.deleteById(id);
    }
}
