package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * FamilyMember entity - join table linking a User to a Family with a specific role.
 * Represents membership records with role-based access control.
 */
@Entity
@Table(name = "family_members", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "family_id"}, name = "uk_family_members_user_family")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(exclude = {"user", "family"}, callSuper = false)
@ToString(exclude = {"user", "family"})
public class FamilyMember extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id", nullable = false)
    private Family family;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private MemberRole role;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    public enum MemberRole {
        ELDER,    // Elderly user - primary beneficiary
        PARENT,   // Content creator & family manager
        CHILD     // Spontaneous sharer
    }

}
