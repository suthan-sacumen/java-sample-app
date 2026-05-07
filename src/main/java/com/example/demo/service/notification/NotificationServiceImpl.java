package com.example.demo.service.notification;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private final NotificationRepository notificationRepository;
    private final MessageSender emailSender;
    private final MessageSender pushSender;

    public NotificationServiceImpl(NotificationRepository notificationRepository,
                                   @Qualifier("emailSender") MessageSender emailSender,
                                   @Qualifier("pushSender") MessageSender pushSender) {
        this.notificationRepository = notificationRepository;
        this.emailSender = emailSender;
        this.pushSender = pushSender;
    }

    @Override
    @Transactional
    public Notification sendNotification(NotificationRequest request) {
        Notification notification = createNotificationEntity(request);
        Notification saved = notificationRepository.save(notification);

        CompletableFuture.runAsync(() -> dispatch(saved))
                .exceptionally(ex -> {
                    LOG.error("Failed to dispatch notification id={}: {}", saved.getId(), ex.getMessage(), ex);
                    return null;
                });

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Notification> getNotificationsByUser(String userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Notification getNotification(String id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException("Notification not found: " + id));
    }

    private void dispatch(Notification notification) {
        try {
            MessageSender sender = selectSender(notification.getChannel());
            sender.send(notification);
            markAsSent(notification);
        } catch (Exception e) {
            LOG.error("Dispatch failed for notification id={}", notification.getId(), e);
            markAsFailed(notification, e.getMessage());
        }
    }

    @Transactional(propagation = org.springframework.transaction.annotation.Propagation.REQUIRES_NEW)
    public void markAsSent(Notification notification) {
        notification.setStatus(NotificationStatus.SENT);
        notificationRepository.save(notification);
    }

    @Transactional(propagation = org.springframework.transaction.annotation.Propagation.REQUIRES_NEW)
    public void markAsFailed(Notification notification, String errorMessage) {
        notification.setStatus(NotificationStatus.FAILED);
        notification.setErrorDescription(errorMessage);
        notificationRepository.save(notification);
    }

    private MessageSender selectSender(NotificationChannel channel) {
        if (channel == null) {
            throw new IllegalArgumentException("Notification channel must not be null");
        }
        return switch (channel) {
            case EMAIL -> emailSender;
            case PUSH -> pushSender;
            default -> throw new UnsupportedOperationException("Unsupported channel: " + channel);
        };
    }

    private Notification createNotificationEntity(NotificationRequest request) {
        Notification notification = new Notification();
        notification.setUserId(request.getUserId());
        notification.setTitle(request.getTitle());
        notification.setBody(request.getBody());
        notification.setChannel(request.getChannel());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setCreatedAt(java.time.Instant.now());
        return notification;
    }
}