package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Event entity - Family calendar events including birthdays, anniversaries, and holidays.
 * Provides reminder notifications to family members.
 */
@Entity
@Table(name = "events", indexes = {
        @Index(name = "idx_events_family", columnList = "family_id, event_date DESC")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class Event extends BaseEntity {

    @Column(name = "family_id", nullable = false)
    private UUID familyId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private EventType type;

    @Column(name = "event_date", nullable = false)
    private LocalDateTime eventDate;

    @Column(name = "related_member_id")
    private UUID relatedMemberId;

    @Column(name = "created_by", nullable = false)
    private UUID createdBy;

    @Column(name = "is_recurring", nullable = false)
    @Builder.Default
    private Boolean isRecurring = false;

    public enum EventType {
        BIRTHDAY,
        ANNIVERSARY,
        HOLIDAY,
        CUSTOM
    }

}
