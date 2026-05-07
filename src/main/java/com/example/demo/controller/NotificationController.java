package com.example.demo.controller;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationController.class);
    // Simple in-memory store for demonstration; replace with a proper service/repository in production
    private final ConcurrentMap<String, NotificationRecord> store = new ConcurrentHashMap<>();

    @PostMapping
    public ResponseEntity<NotificationResponse> sendNotification(@Valid @RequestBody NotificationRequest request) {
        String id = UUID.randomUUID().toString();
        NotificationRecord record = new NotificationRecord(id, request.recipient(), request.message(), request.type(), "SENT");
        store.put(id, record);
        LOGGER.info("Notification sent: id={}, recipient={}", id, request.recipient());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new NotificationResponse(id, "Notification accepted for delivery"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationRecord> getStatus(@PathVariable("id") String id) {
        NotificationRecord record = store.get(id);
        if (record == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(record);
    }

    // ----- DTO definitions -----

    public record NotificationRequest(
            @NotBlank(message = "Recipient must not be blank") String recipient,
            @NotBlank(message = "Message must not be blank") String message,
            String type
    ) {}

    public record NotificationResponse(
            String id,
            String message
    ) {}

    public record NotificationRecord(
            String id,
            String recipient,
            String message,
            String type,
            String status
    ) {}
}