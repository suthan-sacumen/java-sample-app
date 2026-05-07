package com.example.demo.entity.analytics;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a generated analytical report within the system.
 * Each report is associated with a specific type and contains serialized parameters
 * that define its generation criteria. The report content is stored externally
 * (e.g., file system, object storage) and referenced by a storage key.
 */
@Entity
@Table(name = "reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Human-readable title of the report.
     */
    @Column(nullable = false, length = 200)
    private String title;

    /**
     * Detailed description of what the report contains.
     */
    @Column(length = 1000)
    private String description;

    /**
     * Discriminator for the kind of report (e.g., "SALES", "INVENTORY", "FINANCIAL").
     * Used to instantiate the correct report building strategy.
     */
    @Column(name = "report_type", nullable = false, length = 50)
    private String reportType;

    /**
     * JSON string holding the parameters used to generate this report.
     * Schema is defined by the report type.
     */
    @Column(name = "parameters_json", columnDefinition = "TEXT")
    private String parametersJson;

    /**
     * Current status of the report generation lifecycle.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReportStatus status;

    /**
     * Timestamp when the report generation was requested.
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Timestamp when the report was last updated (e.g., status change, regeneration).
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Identifier of the user or service account that requested this report.
     */
    @Column(name = "created_by", length = 100)
    private String createdBy;

    /**
     * Storage key (e.g., object storage path) where the final report artifact is saved.
     * Null if the report has not been generated yet.
     */
    @Column(name = "storage_key", length = 500)
    private String storageKey;

    /**
     * Enum representing the possible states of a report generation process.
     */
    public enum ReportStatus {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        FAILED,
        EXPIRED
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        if (this.status == null) {
            this.status = ReportStatus.PENDING;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}