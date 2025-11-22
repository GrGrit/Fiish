package com.example.veebilehekala.controller.review;

import com.example.veebilehekala.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController {


    private final ReviewService reviewService;

    // ------------------- CREATE REVIEW -------------------
    @PostMapping
    public ReviewResponseDto createReview(@RequestBody ReviewDto request) {
        return reviewService.createReview(request);
    }

    // ------------------- GET ALL REVIEWS -------------------
    @GetMapping
    public List<ReviewResponseDto> getAllReviews() {
        return reviewService.getAllReviews();
    }

    // ------------------- GET REVIEWS BY SHOP ITEM -------------------
    @GetMapping("/shop-item/{shopItemId}")
    public List<ReviewResponseDto> getReviewsByShopItem(@PathVariable Integer shopItemId) {
        return reviewService.getReviewsByShopItem(shopItemId);
    }

    // ------------------- DELETE REVIEW -------------------
    @DeleteMapping("/{id}")
    public void deleteReview(@PathVariable Integer id) {
        reviewService.deleteReview(id);
    }
}
