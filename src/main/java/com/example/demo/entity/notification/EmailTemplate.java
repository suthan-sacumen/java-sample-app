package com.example.demo.entity.notification;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Entity representing a reusable email template stored in the database.
 * <p>
 * Templates support placeholder substitution via {@code {{variableName}}}
 * syntax at send time. Each template is scoped to a tenant and carries
 * a version number to support safe iterative updates.
 */
@Entity
@Table(name = "email_templates")
public class EmailTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false, length = 36)
    private UUID id;

    @NotBlank
    @Size(max = 128)
    @Column(name = "name", nullable = false, length = 128)
    private String name;

    @NotBlank
    @Size(max = 256)
    @Column(name = "subject_template", nullable = false, length = 256)
    private String subjectTemplate;

    @NotBlank
    @Column(name = "body_template", nullable = false, columnDefinition = "TEXT")
    private String bodyTemplate;

    @Size(max = 512)
    @Column(name = "description", length = 512)
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, length = 32)
    private ContentType contentType;

    @NotBlank
    @Size(max = 64)
    @Column(name = "tenant_id", nullable = false, length = 64)
    private String tenantId;

    @Size(max = 32)
    @Column(name = "language_tag", length = 32)
    private String languageTag;

    @NotNull
    @Column(name = "version", nullable = false)
    private Integer version;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    /**
     * Supported email content types.
     */
    public enum ContentType {
        TEXT_PLAIN,
        TEXT_HTML
    }

    /**
     * Default constructor required by JPA.
     */
    protected EmailTemplate() {
    }

    /**
     * Constructs a new template with the minimum required fields.
     *
     * @param name            unique human-readable template name within a tenant
     * @param subjectTemplate subject line with optional placeholders
     * @param bodyTemplate    body with optional placeholders
     * @param contentType     content type of the body
     * @param tenantId        owning tenant identifier
     */
    public EmailTemplate(final String name,
                         final String subjectTemplate,
                         final String bodyTemplate,
                         final ContentType contentType,
                         final String tenantId) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.subjectTemplate = Objects.requireNonNull(subjectTemplate, "subjectTemplate must not be null");
        this.bodyTemplate = Objects.requireNonNull(bodyTemplate, "bodyTemplate must not be null");
        this.contentType = Objects.requireNonNull(contentType, "contentType must not be null");
        this.tenantId = Objects.requireNonNull(tenantId, "tenantId must not be null");
        this.version = 1;
        this.isActive = true;
    }

    /**
     * Sets creation and update timestamps before first persistence.
     */
    @PrePersist
    protected void onCreate() {
        final OffsetDateTime now = OffsetDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.version == null) {
            this.version = 1;
        }
        if (this.isActive == null) {
            this.isActive = true;
        }
    }

    /**
     * Updates the modification timestamp before every update.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

    /**
     * Increments the version number and marks the template as needing an update.
     * Typically called before persisting a revision.
     */
    public void incrementVersion() {
        this.version = this.version == null ? 1 : this.version + 1;
    }

    // ---- Getters and Setters ----

    public UUID getId() {
        return id;
    }

    public void setId(final UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getSubjectTemplate() {
        return subjectTemplate;
    }

    public void setSubjectTemplate(final String subjectTemplate) {
        this.subjectTemplate = subjectTemplate;
    }

    public String getBodyTemplate() {
        return bodyTemplate;
    }

    public void setBodyTemplate(final String bodyTemplate) {
        this.bodyTemplate = bodyTemplate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public void setContentType(final ContentType contentType) {
        this.contentType = contentType;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(final String tenantId) {
        this.tenantId = tenantId;
    }

    public String getLanguageTag() {
        return languageTag;
    }

    public void setLanguageTag(final String languageTag) {
        this.languageTag = languageTag;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(final Integer version) {
        this.version = version;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof final EmailTemplate that)) {
            return false;
        }
        return Objects.equals(tenantId, that.tenantId)
                && Objects.equals(name, that.name)
                && Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tenantId, name, version);
    }

    @Override
    public String toString() {
        return "EmailTemplate{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", tenantId='" + tenantId + '\''
                + ", version=" + version
                + ", isActive=" + isActive
                + '}';
    }
}