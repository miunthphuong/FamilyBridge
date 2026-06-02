package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * AISummary entity - Daily, weekly, or monthly AI-generated narrative summary of family activity.
 * Automatically generated and pushed to elder members for easy consumption.
 */
@Entity
@Table(name = "ai_summaries", indexes = {
        @Index(name = "idx_ai_summaries_family", columnList = "family_id, type, period_end DESC")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class AISummary extends BaseEntity {

    @Column(name = "family_id", nullable = false)
    private UUID familyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private SummaryType type;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "period_start", nullable = false)
    private LocalDateTime periodStart;

    @Column(name = "period_end", nullable = false)
    private LocalDateTime periodEnd;

    @Column(name = "generated_at", nullable = false)
    private LocalDateTime generatedAt;

    @Column(name = "is_sent", nullable = false)
    @Builder.Default
    private Boolean isSent = false;

    public enum SummaryType {
        DAILY, WEEKLY, MONTHLY
    }

}
