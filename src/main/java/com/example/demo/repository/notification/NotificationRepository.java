package com.example.demo.repository.notification;

import com.example.demo.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for managing Notification entities.
 * Provides standard CRUD operations and custom query methods.
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    /**
     * Find all notifications for a specific user.
     *
     * @param userId the user ID
     * @return list of notifications for the user
     */
    List<Notification> findByUserId(Long userId);

    /**
     * Find all notifications with a specific status.
     *
     * @param status the notification status
     * @return list of notifications with the given status
     */
    List<Notification> findByStatus(String status);

    /**
     * Find all unread notifications for a user.
     *
     * @param userId the user ID
     * @param read   whether the notification has been read
     * @return list of unread notifications for the user
     */
    List<Notification> findByUserIdAndRead(Long userId, boolean read);
}