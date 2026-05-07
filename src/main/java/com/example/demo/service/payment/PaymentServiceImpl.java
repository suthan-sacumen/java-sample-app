package com.example.demo.service.payment;

import com.example.demo.client.PaymentGatewayClient;
import com.example.demo.client.PaymentGatewayResponse;
import com.example.demo.dto.PaymentRequest;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.exception.PaymentNotFoundException;
import com.example.demo.exception.PaymentProcessingException;
import com.example.demo.model.Payment;
import com.example.demo.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentServiceImpl.class);

    private final PaymentRepository paymentRepository;
    private final PaymentGatewayClient paymentGatewayClient;

    @Autowired
    public PaymentServiceImpl(PaymentRepository paymentRepository, PaymentGatewayClient paymentGatewayClient) {
        this.paymentRepository = paymentRepository;
        this.paymentGatewayClient = paymentGatewayClient;
    }

    @Override
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        logger.info("Processing payment for order: {}", request.getOrderId());
        validatePaymentRequest(request);

        Payment payment = new Payment();
        payment.setPaymentId(UUID.randomUUID().toString());
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setCurrency(request.getCurrency());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus("PENDING");
        payment.setCreatedAt(LocalDateTime.now());

        paymentRepository.save(payment);

        try {
            PaymentGatewayResponse gatewayResponse = paymentGatewayClient.charge(request);
            payment.setTransactionId(gatewayResponse.getTransactionId());
            payment.setStatus(gatewayResponse.isSuccess() ? "COMPLETED" : "FAILED");
            payment.setGatewayResponse(gatewayResponse.getRawResponse());
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);

            logger.info("Payment processed successfully for paymentId: {}", payment.getPaymentId());
            return mapToPaymentResponse(payment);
        } catch (Exception e) {
            logger.error("Payment processing failed for order: {}", request.getOrderId(), e);
            payment.setStatus("FAILED");
            payment.setGatewayResponse(e.getMessage());
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);
            throw new PaymentProcessingException("Payment processing failed", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentResponse getPaymentStatus(String paymentId) {
        logger.debug("Fetching payment status for paymentId: {}", paymentId);
        Optional<Payment> paymentOpt = paymentRepository.findByPaymentId(paymentId);
        if (paymentOpt.isEmpty()) {
            throw new PaymentNotFoundException("Payment not found with id: " + paymentId);
        }
        return mapToPaymentResponse(paymentOpt.get());
    }

    private void validatePaymentRequest(PaymentRequest request) {
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (request.getOrderId() == null || request.getOrderId().isBlank()) {
            throw new IllegalArgumentException("Order ID is required");
        }
        if (request.getPaymentMethod() == null || request.getPaymentMethod().isBlank()) {
            throw new IllegalArgumentException("Payment method is required");
        }
    }

    private PaymentResponse mapToPaymentResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(payment.getPaymentId());
        response.setOrderId(payment.getOrderId());
        response.setAmount(payment.getAmount());
        response.setCurrency(payment.getCurrency());
        response.setStatus(payment.getStatus());
        response.setTransactionId(payment.getTransactionId());
        response.setCreatedAt(payment.getCreatedAt());
        response.setUpdatedAt(payment.getUpdatedAt());
        return response;
    }
}