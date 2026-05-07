package com.example.demo.service.payment;

import com.example.demo.dto.PaymentRequest;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.dto.RefundRequest;
import com.example.demo.dto.RefundResponse;
import com.example.demo.exception.PaymentProcessingException;
import com.example.demo.exception.PaymentNotFoundException;

/**
 * Service interface for payment operations.
 * Provides methods to process payments, issue refunds, and retrieve payment status.
 */
public interface PaymentService {

    /**
     * Processes a payment based on the given request.
     *
     * @param request the payment request containing amount, currency, and payment method details
     * @return a response containing the transaction ID and status
     * @throws PaymentProcessingException if the payment cannot be processed
     */
    PaymentResponse processPayment(PaymentRequest request) throws PaymentProcessingException;

    /**
     * Issues a refund for a previously processed payment.
     *
     * @param request the refund request containing the original transaction ID and refund amount
     * @return a response indicating the refund status
     * @throws PaymentNotFoundException if the original payment is not found
     * @throws PaymentProcessingException if the refund fails
     */
    RefundResponse refundPayment(RefundRequest request) throws PaymentNotFoundException, PaymentProcessingException;

    /**
     * Retrieves the current status of a payment by its transaction ID.
     *
     * @param transactionId the unique identifier of the payment
     * @return the payment response with the latest status
     * @throws PaymentNotFoundException if no payment exists with the given ID
     */
    PaymentResponse getPaymentStatus(String transactionId) throws PaymentNotFoundException;
}