package com.familybridge.common.repository;

import com.familybridge.common.entity.AIConversation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AIConversationRepository extends PagingAndSortingRepository<AIConversation, UUID> {
    @Query("SELECT ac FROM AIConversation ac WHERE ac.userId = ?1 ORDER BY ac.createdAt DESC")
    Page<AIConversation> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    @Query("SELECT ac FROM AIConversation ac WHERE ac.familyId = ?1 ORDER BY ac.createdAt DESC")
    Page<AIConversation> findByFamilyIdOrderByCreatedAtDesc(UUID familyId, Pageable pageable);

    @Query("SELECT COUNT(ac) FROM AIConversation ac WHERE ac.userId = ?1")
    long countByUserId(UUID userId);

    @Query("SELECT COUNT(ac) FROM AIConversation ac WHERE ac.familyId = ?1")
    long countByFamilyId(UUID familyId);
}
