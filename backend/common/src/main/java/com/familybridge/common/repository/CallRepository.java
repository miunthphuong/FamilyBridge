package com.familybridge.common.repository;

import com.familybridge.common.entity.Call;
import com.familybridge.common.entity.Call.CallStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface CallRepository extends PagingAndSortingRepository<Call, UUID> {
    @Query("SELECT c FROM Call c WHERE c.callerId = ?1 ORDER BY c.startedAt DESC")
    Page<Call> findByCallerOrderByStartedAtDesc(UUID callerId, Pageable pageable);

    @Query("SELECT c FROM Call c WHERE c.receiverId = ?1 ORDER BY c.startedAt DESC")
    Page<Call> findByReceiverOrderByStartedAtDesc(UUID receiverId, Pageable pageable);

    @Query("SELECT c FROM Call c WHERE c.familyId = ?1 ORDER BY c.startedAt DESC")
    Page<Call> findByFamilyIdOrderByStartedAtDesc(UUID familyId, Pageable pageable);

    @Query("SELECT c FROM Call c WHERE (c.callerId = ?1 OR c.receiverId = ?1) AND c.status = ?2 ORDER BY c.startedAt DESC")
    Page<Call> findByUserAndStatus(UUID userId, CallStatus status, Pageable pageable);

    @Query("SELECT c FROM Call c WHERE c.familyId = ?1 AND c.status = 'AI_INTERCEPTED' ORDER BY c.startedAt DESC")
    List<Call> findAIInterceptedCalls(UUID familyId);

    @Query("SELECT COUNT(c) FROM Call c WHERE c.receiverId = ?1 AND c.status = 'MISSED'")
    long countMissedCallsForUser(UUID userId);

    @Query("SELECT c FROM Call c WHERE c.familyId = ?1 AND c.startedAt BETWEEN ?2 AND ?3 ORDER BY c.startedAt DESC")
    List<Call> findCallsInDateRange(UUID familyId, LocalDateTime startDate, LocalDateTime endDate);
}
