package com.example.demo.repository.product;

import com.example.demo.model.product.ProductReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {

    List<ProductReview> findByProductId(Long productId);

    Optional<ProductReview> findByUserIdAndProductId(Long userId, Long productId);
}