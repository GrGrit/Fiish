package com.example.veebilehekala.controller.review;

import com.example.veebilehekala.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    @PostMapping
    @Operation(summary = "Create review", description = "Create new review")
    @ApiResponse(responseCode = "201", description = "Review created")
    public ReviewResponseDto createReview(@RequestBody ReviewDto request) {
        return reviewService.createReview(request);
    }

    @PutMapping("{shopItemId}")
    public ReviewResponseDto updateReview(@PathVariable Long shopItemId, @RequestBody ReviewDto request) {
        // TODO;
    }

    @GetMapping
    @Operation(summary = "Get all reviews", description = "Get all reviews")
    @ApiResponse(responseCode = "200", description = "Found and return reviews")
    public List<ReviewResponseDto> getAllReviews() {
        return reviewService.getAllReviews();
    }

    @GetMapping("/{shopItemId}")
    @Operation( summary = "Get all reviews for a shop item",
            description = "Returns a list of all reviews written for the specified shop item.")
    @ApiResponse(responseCode = "200", description = "Found and return reviews")
    public List<ReviewResponseDto> getReviewsByShopItem(@PathVariable Integer shopItemId) {
        return reviewService.getReviewsByShopItem(shopItemId);
    }

    @GetMapping("/Avg/{shopItemId}")
    @Operation(summary = "Get average rating by shop item", description = "Calculates and returns average rating for shop item")
    @ApiResponse(responseCode = "200", description = "Average rating returned")
    public double getReviewAvgByShopItem(@PathVariable Integer shopItemId) {
        List<ReviewResponseDto> reviews = getReviewsByShopItem(shopItemId);
        double rating = 0;

        if (reviews.isEmpty()) {
            return 0.0;
        }
        for (ReviewResponseDto review : reviews) {
            rating += review.getRating();
        }

        return rating / reviews.size();
    }

    @GetMapping("/Amount/{shopItemId}")
    @Operation(summary = "Get amount of reviews by shop item", description = "Returns how many reviews this shop item has.")
    @ApiResponse(responseCode = "200", description = "Review count returned")
    public Integer getReviewAmountByShopItem(@PathVariable Integer shopItemId) {
        List<ReviewResponseDto> reviews = getReviewsByShopItem(shopItemId);
        if (reviews.isEmpty()) {
            return 0;
        }
        return reviews.size();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete review", description = "Delete review")
    @ApiResponse(responseCode = "204", description = "Review deleted")
    public void deleteReview(@PathVariable Integer id) {
        reviewService.deleteReview(id);
    }
}
