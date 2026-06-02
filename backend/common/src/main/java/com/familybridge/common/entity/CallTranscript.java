package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * CallTranscript entity - Audio recording, STT transcript, and AI summary for an intercepted call.
 * Stores the complete conversation record for family members to review later.
 */
@Entity
@Table(name = "call_transcripts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class CallTranscript extends BaseEntity {

    @Column(name = "call_id", nullable = false, unique = true)
    private UUID callId;

    @Column(name = "audio_url", columnDefinition = "TEXT")
    private String audioUrl;

    @Column(name = "transcript", columnDefinition = "TEXT")
    private String transcript;

    @Column(name = "summary", columnDefinition = "TEXT")
    private String summary;

    @Column(name = "duration_seconds")
    private Long durationSeconds;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

}
