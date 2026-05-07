package com.example.demo.service.shipping;

import com.example.demo.model.Shipment;
import com.example.demo.model.ShippingRateRequest;
import com.example.demo.model.ShippingRateResponse;
import com.example.demo.repository.ShipmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * Implementation of the ShippingService interface.
 * Provides core shipping operations such as rate calculation,
 * shipment creation, status updates, and cancellation.
 */
@Service
public class ShippingServiceImpl implements ShippingService {

    private static final Logger logger = LoggerFactory.getLogger(ShippingServiceImpl.class);

    private final ShipmentRepository shipmentRepository;
    private final RestTemplate restTemplate;

    @Autowired
    public ShippingServiceImpl(ShipmentRepository shipmentRepository, RestTemplate restTemplate) {
        this.shipmentRepository = shipmentRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public ShippingRateResponse calculateShippingRate(ShippingRateRequest request) {
        // In a real implementation, this would call an external shipping carrier API
        // For now, return a mock rate based on weight and distance
        BigDecimal weight = request.getWeight();
        BigDecimal distance = request.getDistance();
        BigDecimal rate = weight.multiply(distance).multiply(BigDecimal.valueOf(0.05));
        logger.info("Calculated shipping rate: {} for request: {}", rate, request);
        return new ShippingRateResponse(rate, "USD", "Standard");
    }

    @Override
    public Shipment createShipment(Shipment shipment) {
        shipment.setShipmentId(UUID.randomUUID().toString());
        shipment.setCreatedAt(LocalDateTime.now());
        shipment.setStatus("CREATED");
        Shipment saved = shipmentRepository.save(shipment);
        logger.info("Created shipment with ID: {}", saved.getShipmentId());
        return saved;
    }

    @Override
    public Optional<Shipment> getShipmentById(String shipmentId) {
        return shipmentRepository.findById(shipmentId);
    }

    @Override
    public Shipment updateShipmentStatus(String shipmentId, String newStatus) {
        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new RuntimeException("Shipment not found with ID: " + shipmentId));
        shipment.setStatus(newStatus);
        shipment.setUpdatedAt(LocalDateTime.now());
        Shipment updated = shipmentRepository.save(shipment);
        logger.info("Updated shipment {} status to {}", shipmentId, newStatus);
        return updated;
    }

    @Override
    public void cancelShipment(String shipmentId) {
        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new RuntimeException("Shipment not found with ID: " + shipmentId));
        shipment.setStatus("CANCELLED");
        shipment.setUpdatedAt(LocalDateTime.now());
        shipmentRepository.save(shipment);
        logger.info("Cancelled shipment {}", shipmentId);
    }
}