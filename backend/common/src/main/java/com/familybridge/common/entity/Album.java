package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * Album entity - Collection of Media grouped by theme or time period.
 * Supports storytelling features with AI-generated narratives.
 */
@Entity
@Table(name = "albums", indexes = {
        @Index(name = "idx_albums_family", columnList = "family_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class Album extends BaseEntity {

    @Column(name = "family_id", nullable = false)
    private UUID familyId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "created_by", nullable = false)
    private UUID createdBy;

    @Column(name = "cover_url", columnDefinition = "TEXT")
    private String coverUrl;

    @Column(name = "media_count", nullable = false)
    @Builder.Default
    private Integer mediaCount = 0;

    @Column(name = "is_public", nullable = false)
    @Builder.Default
    private Boolean isPublic = false;

}
