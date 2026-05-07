package com.example.demo.service.notification;

import com.example.demo.model.NotificationRequest;
import com.example.demo.model.NotificationResponse;

/**
 * Service interface for sending notifications via various channels.
 */
public interface NotificationService {

    /**
     * Sends a notification based on the provided request.
     *
     * @param request the notification request containing channel, recipient, and content
     * @return the response with status and tracking ID
     */
    NotificationResponse send(NotificationRequest request);

    /**
     * Sends an email notification.
     *
     * @param to      recipient email address
     * @param subject email subject
     * @param body    email body
     */
    void sendEmail(String to, String subject, String body);

    /**
     * Sends an SMS notification.
     *
     * @param phoneNumber recipient phone number
     * @param message     SMS message content
     */
    void sendSms(String phoneNumber, String message);
}