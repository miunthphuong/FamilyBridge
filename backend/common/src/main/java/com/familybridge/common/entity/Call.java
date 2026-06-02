package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Call entity - In-app call record between two family members.
 * Tracks call status, timing, and whether AI intercepted the call.
 */
@Entity
@Table(name = "calls", indexes = {
        @Index(name = "idx_calls_caller_id", columnList = "caller_id, started_at DESC")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class Call extends BaseEntity {

    @Column(name = "caller_id", nullable = false)
    private UUID callerId;

    @Column(name = "receiver_id", nullable = false)
    private UUID receiverId;

    @Column(name = "family_id", nullable = false)
    private UUID familyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CallStatus status;

    @Column(name = "started_at", nullable = false)
    private LocalDateTime startedAt;

    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    @Column(name = "duration_seconds")
    private Long durationSeconds;

    public enum CallStatus {
        INITIATED,
        ACTIVE,
        AI_INTERCEPTED,
        ENDED,
        MISSED
    }

}
