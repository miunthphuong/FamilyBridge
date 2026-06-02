package com.familybridge.common.repository;

import com.familybridge.common.entity.AISummary;
import com.familybridge.common.entity.AISummary.SummaryType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AISummaryRepository extends PagingAndSortingRepository<AISummary, UUID> {
    @Query("SELECT s FROM AISummary s WHERE s.familyId = ?1 AND s.type = ?2 ORDER BY s.periodEnd DESC")
    Page<AISummary> findByFamilyAndTypeOrderByPeriodEndDesc(UUID familyId, SummaryType type, Pageable pageable);

    @Query("SELECT s FROM AISummary s WHERE s.familyId = ?1 ORDER BY s.periodEnd DESC")
    Page<AISummary> findByFamilyIdOrderByPeriodEndDesc(UUID familyId, Pageable pageable);

    @Query("SELECT s FROM AISummary s WHERE s.familyId = ?1 AND s.isSent = false ORDER BY s.generatedAt ASC")
    List<AISummary> findUnsentSummariesByFamily(UUID familyId);

    @Query("SELECT s FROM AISummary s WHERE s.familyId = ?1 AND s.periodEnd BETWEEN ?2 AND ?3 ORDER BY s.periodEnd DESC")
    List<AISummary> findSummariesInDateRange(UUID familyId, LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT COUNT(s) FROM AISummary s WHERE s.familyId = ?1 AND s.isSent = false")
    long countUnsentSummaries(UUID familyId);
}
