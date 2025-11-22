package com.example.veebilehekala.repository;

import com.example.veebilehekala.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
    List<Review> findByShopItemId(Integer shopItemId);
    List<Review> findByCustomerId(Integer customerId);
    // So that theres only one review per customer on a product
    boolean existsByCustomerNameAndShopItemId(String customerName, Integer shopItemId);
}