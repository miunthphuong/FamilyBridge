package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * FaceTag entity - AI-generated or manually confirmed tag identifying a family member in Media.
 * Includes face detection confidence score and bounding box coordinates.
 */
@Entity
@Table(name = "face_tags", indexes = {
        @Index(name = "idx_face_tags_media_id", columnList = "media_id"),
        @Index(name = "idx_face_tags_member_id", columnList = "member_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class FaceTag extends BaseEntity {

    @Column(name = "media_id", nullable = false)
    private UUID mediaId;

    @Column(name = "member_id", nullable = false)
    private UUID memberId;

    @Column(name = "confidence")
    private Float confidence;

    @Column(name = "bounding_box", columnDefinition = "JSONB")
    private String boundingBox;

    @Column(name = "confirmed_by")
    private UUID confirmedBy;

    @Column(name = "is_confirmed", nullable = false)
    @Builder.Default
    private Boolean isConfirmed = false;

}
