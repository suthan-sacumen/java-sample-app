package com.example.demo.mapper.notification;

import com.example.demo.model.Notification;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * MyBatis mapper interface for {@link Notification} persistence.
 * <p>
 * Provides CRUD operations and custom queries for the notifications table.
 */
@Mapper
public interface NotificationMapper {

    /**
     * Retrieves a notification by its unique identifier.
     *
     * @param id the notification ID
     * @return the matching notification or {@code null} if not found
     */
    @Select("SELECT id, recipient, subject, body, status, created_at, sent_at " +
            "FROM notifications WHERE id = #{id}")
    Notification findById(@Param("id") Long id);

    /**
     * Returns all notifications ordered by creation time descending.
     *
     * @return list of all notifications
     */
    @Select("SELECT id, recipient, subject, body, status, created_at, sent_at " +
            "FROM notifications ORDER BY created_at DESC")
    List<Notification> findAll();

    /**
     * Inserts a new notification record. The generated primary key is set
     * back into the provided object if the database supports auto-generation.
     *
     * @param notification the notification to persist
     * @return the number of affected rows
     */
    @Insert("INSERT INTO notifications (recipient, subject, body, status, created_at) " +
            "VALUES (#{recipient}, #{subject}, #{body}, #{status}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Notification notification);

    /**
     * Updates an existing notification record identified by its ID.
     * Only non-null fields in the parameter object are considered for update.
     *
     * @param notification the notification with updated values
     * @return the number of affected rows
     */
    @Update("UPDATE notifications SET " +
            "recipient = #{recipient}, " +
            "subject = #{subject}, " +
            "body = #{body}, " +
            "status = #{status}, " +
            "sent_at = #{sentAt} " +
            "WHERE id = #{id}")
    int update(Notification notification);

    /**
     * Deletes a notification by its ID.
     *
     * @param id the notification ID to delete
     * @return the number of deleted rows (0 or 1)
     */
    @Delete("DELETE FROM notifications WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    /**
     * Counts notifications with a given status.
     *
     * @param status the notification status (e.g., PENDING, SENT, FAILED)
     * @return the count of matching records
     */
    @Select("SELECT COUNT(*) FROM notifications WHERE status = #{status}")
    long countByStatus(@Param("status") String status);
}