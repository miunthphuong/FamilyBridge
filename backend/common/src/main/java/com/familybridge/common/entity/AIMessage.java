package com.familybridge.common.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * AIMessage entity - Individual messages within an AI conversation.
 * Stores role (user/assistant), content, and embeddings for RAG retrieval.
 */
@Entity
@Table(name = "ai_messages", indexes = {
        @Index(name = "idx_ai_messages_conversation", columnList = "conversation_id, sequence_num")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
public class AIMessage extends BaseEntity {

    @Column(name = "conversation_id", nullable = false)
    private UUID conversationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private MessageRole role;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "sequence_num", nullable = false)
    private Integer sequenceNum;

    @Column(name = "embedding", columnDefinition = "vector(1536)")
    private String embedding;

    public enum MessageRole {
        USER, ASSISTANT
    }

}
