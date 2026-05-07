package com.example.demo.dto.analytics;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;
import java.util.Map;

/**
 * Data Transfer Object representing an event log entry returned to clients.
 */
public class EventLogResponse {

    private String id;
    private Instant timestamp;
    private String eventType;
    private String message;
    private Map<String, Object> metadata;

    public EventLogResponse() {
    }

    public EventLogResponse(String id, Instant timestamp, String eventType, String message, Map<String, Object> metadata) {
        this.id = id;
        this.timestamp = timestamp;
        this.eventType = eventType;
        this.message = message;
        this.metadata = metadata;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ", timezone = "UTC")
    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
}