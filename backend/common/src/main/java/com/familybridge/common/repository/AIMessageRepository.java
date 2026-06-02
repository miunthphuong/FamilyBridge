package com.familybridge.common.repository;

import com.familybridge.common.entity.AIMessage;
import com.familybridge.common.entity.AIMessage.MessageRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AIMessageRepository extends PagingAndSortingRepository<AIMessage, UUID> {
    @Query("SELECT am FROM AIMessage am WHERE am.conversationId = ?1 ORDER BY am.sequenceNum ASC")
    Page<AIMessage> findByConversationIdOrderBySequenceNum(UUID conversationId, Pageable pageable);

    @Query("SELECT am FROM AIMessage am WHERE am.conversationId = ?1 ORDER BY am.sequenceNum ASC")
    List<AIMessage> findByConversationIdOrderBySequenceNum(UUID conversationId);

    @Query("SELECT am FROM AIMessage am WHERE am.conversationId = ?1 AND am.role = ?2 ORDER BY am.sequenceNum DESC LIMIT 1")
    AIMessage findLastMessageByConversationAndRole(UUID conversationId, MessageRole role);

    @Query("SELECT COUNT(am) FROM AIMessage am WHERE am.conversationId = ?1")
    long countByConversationId(UUID conversationId);

    @Query("SELECT am FROM AIMessage am WHERE am.embedding IS NOT NULL AND am.conversationId = ?1")
    List<AIMessage> findMessagesWithEmbeddings(UUID conversationId);
}
