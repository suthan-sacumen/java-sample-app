package com.example.demo.dto.analytics;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.Instant;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for logging an analytics event")
public class EventLogRequest {

    @NotNull
    @Schema(description = "Timestamp of the event", example = "2023-10-01T12:00:00Z")
    private Instant timestamp;

    @NotBlank
    @Schema(description = "Type of event (e.g., PAGE_VIEW, CLICK, ERROR)", example = "PAGE_VIEW")
    private String eventType;

    @NotBlank
    @Schema(description = "Source of the event, such as page URL or microservice name", example = "/home")
    private String source;

    @Schema(description = "Human-readable description of the event", example = "User viewed home page")
    private String description;

    @Schema(description = "Additional metadata as key-value pairs")
    private Map<String, Object> metadata;
}