package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Invitation entity - Family membership invitation sent to users.
 * Tracks invitation status and expiration for member onboarding flow.
 */
@Entity
@Table(name = "invitations", indexes = {
        @Index(name = "idx_invitations_family", columnList = "family_id"),
        @Index(name = "idx_invitations_email", columnList = "email"),
        @Index(name = "idx_invitations_status", columnList = "status")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class Invitation extends BaseEntity {

    @Column(name = "family_id", nullable = false)
    private UUID familyId;

    @Column(name = "invited_by", nullable = false)
    private UUID invitedBy;

    @Column(name = "email", nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private FamilyMember.MemberRole role;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private InviteStatus status = InviteStatus.PENDING;

    @Column(name = "token", nullable = false, unique = true)
    private String token;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "accepted_at")
    private LocalDateTime acceptedAt;

    @Column(name = "accepted_by")
    private UUID acceptedBy;

    public enum InviteStatus {
        PENDING, ACCEPTED, DECLINED, EXPIRED
    }

}
