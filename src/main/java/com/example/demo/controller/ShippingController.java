package com.example.demo.controller;

import com.example.demo.dto.TrackingResponse;
import com.example.demo.dto.TrackingUpdateRequest;
import com.example.demo.service.ShippingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    private final ShippingService shippingService;

    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    @GetMapping("/track/{trackingNumber}")
    public ResponseEntity<TrackingResponse> getTrackingStatus(@PathVariable String trackingNumber) {
        TrackingResponse response = shippingService.getTrackingStatus(trackingNumber);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/track")
    public ResponseEntity<TrackingResponse> createTracking(@Valid @RequestBody TrackingUpdateRequest request) {
        TrackingResponse response = shippingService.createTracking(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/track/{trackingNumber}")
    public ResponseEntity<TrackingResponse> updateTracking(@PathVariable String trackingNumber,
                                                           @Valid @RequestBody TrackingUpdateRequest request) {
        TrackingResponse response = shippingService.updateTracking(trackingNumber, request);
        return ResponseEntity.ok(response);
    }
}