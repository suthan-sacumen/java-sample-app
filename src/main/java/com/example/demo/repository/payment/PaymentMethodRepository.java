package com.example.demo.repository.payment;

import com.example.demo.model.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link PaymentMethod} entities.
 * Provides standard CRUD operations and custom query methods
 * for payment method access.
 */
@Repository
public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {

    /**
     * Finds the default payment method for a given user.
     *
     * @param userId the ID of the user
     * @return an {@link Optional} containing the default payment method if found
     */
    Optional<PaymentMethod> findByUserIdAndDefaultFlagTrue(Long userId);
}