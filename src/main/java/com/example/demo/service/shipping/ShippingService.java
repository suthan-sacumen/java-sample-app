package com.example.demo.service.shipping;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Service interface for shipping operations in the microservice.
 * Provides methods for rate calculation, shipment creation, tracking, and cancellation.
 */
public interface ShippingService {

    /**
     * Request payload for shipping rate calculation or shipment creation.
     */
    record ShippingRequest(
            String orderId,
            Address origin,
            Address destination,
            List<PackageItem> items,
            BigDecimal declaredValue) {
    }

    /**
     * Represents a physical address.
     */
    record Address(
            String street,
            String city,
            String state,
            String zipCode,
            String country) {
    }

    /**
     * Describes a single package item with dimensions and weight.
     */
    record PackageItem(
            String description,
            double weightKg,
            double lengthCm,
            double widthCm,
            double heightCm) {
    }

    /**
     * Response containing shipping cost, tracking number, and estimated delivery.
     */
    record ShippingResponse(
            String trackingNumber,
            BigDecimal shippingCost,
            LocalDateTime estimatedDelivery,
            String carrier) {
    }

    /**
     * Tracking information for a shipment.
     */
    record TrackingInfo(
            String trackingNumber,
            String status,
            LocalDateTime lastUpdate,
            String location) {
    }

    /**
     * Calculates shipping cost and estimated delivery without creating a shipment.
     *
     * @param request the shipping details
     * @return a response with cost and estimated delivery
     */
    ShippingResponse calculateShipping(ShippingRequest request);

    /**
     * Creates a new shipment and returns tracking information.
     *
     * @param request the shipment details
     * @return a response with tracking number and cost
     */
    ShippingResponse createShipment(ShippingRequest request);

    /**
     * Retrieves the current tracking status for a shipment.
     *
     * @param trackingNumber the unique tracking identifier
     * @return the latest tracking information
     */
    TrackingInfo trackShipment(String trackingNumber);

    /**
     * Cancels an existing shipment if still possible.
     *
     * @param trackingNumber the tracking number of the shipment to cancel
     */
    void cancelShipment(String trackingNumber);
}