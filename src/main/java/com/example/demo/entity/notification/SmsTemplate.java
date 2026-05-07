package com.example.demo.entity.notification;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Represents an SMS template used for composing and sending text messages.
 * Templates may contain placeholders (e.g., {{code}}, {{name}}) that are
 * replaced at send time with actual values.
 */
@Entity
@Table(name = "sms_templates")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SmsTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Human-readable name for the template, e.g., "OTP Verification".
     */
    @NotBlank(message = "Template name is required")
    @Size(max = 100, message = "Template name must not exceed 100 characters")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * The SMS content body with optional placeholders.
     * Example: "Your verification code is {{code}}. Valid for 5 minutes."
     */
    @NotBlank(message = "Template content is required")
    @Size(max = 1600, message = "Template content must not exceed 1600 characters")
    @Column(name = "content", nullable = false, length = 1600)
    private String content;

    /**
     * Optional description of the template's purpose.
     */
    @Size(max = 500, message = "Description must not exceed 500 characters")
    @Column(name = "description", length = 500)
    private String description;

    /**
     * Whether the template is active and can be used for sending.
     */
    @Column(name = "active", nullable = false)
    private boolean active = true;

    /**
     * Timestamp when the template was created.
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Timestamp when the template was last modified.
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}