package com.example.demo.dto.payment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO representing the response of a payment transaction.
 * Contains all relevant details about a transaction after processing.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private String transactionId;
    private BigDecimal amount;
    private String currency;
    private String status;
    private LocalDateTime timestamp;

    // Additional fields such as description or gateway reference can be added here
}