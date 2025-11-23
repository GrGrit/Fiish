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

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
@Tag(name = "Reviews", description = "Reviews API")
public class ReviewController {


    private final ReviewService reviewService;

    // ------------------- CREATE REVIEW -------------------
    @PostMapping
    @Operation(summary = "Create review", description = "Create new review")
    @ApiResponse(responseCode = "201", description = "Review created")
    public ReviewResponseDto createReview(@RequestBody ReviewDto request) {
        return reviewService.createReview(request);
    }

    // ------------------- GET ALL REVIEWS -------------------
    @GetMapping
    @Operation(summary = "Get all reviews", description = "Get all reviews")
    @ApiResponse(responseCode = "200", description = "Found and return reviews")
    public List<ReviewResponseDto> getAllReviews() {
        return reviewService.getAllReviews();
    }

    // ------------------- GET REVIEWS BY SHOP ITEM -------------------
    @GetMapping("/shop-item/{shopItemId}")
    @Operation(summary = "Get reviews by shop item", description = "Get reviews by shop item")
    @ApiResponse(responseCode = "200", description = "Found and return reviews")
    public List<ReviewResponseDto> getReviewsByShopItem(@PathVariable Integer shopItemId) {
        return reviewService.getReviewsByShopItem(shopItemId);
    }

    // ------------------- DELETE REVIEW -------------------
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete review", description = "Delete review")
    @ApiResponse(responseCode = "204", description = "Review deleted")
    public void deleteReview(@PathVariable Integer id) {
        reviewService.deleteReview(id);
    }
}
