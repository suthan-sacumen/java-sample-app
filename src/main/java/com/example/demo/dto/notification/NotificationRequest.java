package com.example.demo.dto.notification;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Objects;

public class NotificationRequest {

    public enum NotificationType {
        EMAIL, SMS, PUSH
    }

    @NotBlank(message = "Recipient must not be blank")
    private String recipient;

    @NotBlank(message = "Message must not be blank")
    private String message;

    @NotNull(message = "Type must not be null")
    private NotificationType type;

    public NotificationRequest() {
    }

    public NotificationRequest(String recipient, String message, NotificationType type) {
        this.recipient = recipient;
        this.message = message;
        this.type = type;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NotificationRequest)) return false;
        NotificationRequest that = (NotificationRequest) o;
        return Objects.equals(recipient, that.recipient) &&
               Objects.equals(message, that.message) &&
               type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(recipient, message, type);
    }

    @Override
    public String toString() {
        return "NotificationRequest{" +
               "recipient='" + recipient + '\'' +
               ", message='" + message + '\'' +
               ", type=" + type +
               '}';
    }
}