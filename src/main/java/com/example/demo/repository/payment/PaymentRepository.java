package com.example.demo.repository.payment;

import com.example.demo.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link Payment} entities.
 * Provides standard CRUD operations and custom query methods.
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    /**
     * Finds a payment by its unique transaction identifier.
     *
     * @param transactionId the external transaction ID
     * @return an Optional containing the payment if found
     */
    Optional<Payment> findByTransactionId(String transactionId);

    /**
     * Checks if a payment exists for the given transaction ID.
     *
     * @param transactionId the transaction ID to check
     * @return true if a payment with the given transaction ID exists
     */
    boolean existsByTransactionId(String transactionId);
}