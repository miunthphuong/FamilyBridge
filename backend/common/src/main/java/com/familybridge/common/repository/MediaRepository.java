package com.familybridge.common.repository;

import com.familybridge.common.entity.Media;
import com.familybridge.common.entity.Media.MediaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface MediaRepository extends PagingAndSortingRepository<Media, UUID> {
    @Query("SELECT m FROM Media m WHERE m.familyId = ?1 ORDER BY m.uploadedAt DESC")
    Page<Media> findByFamilyIdOrderByUploadedAtDesc(UUID familyId, Pageable pageable);

    @Query("SELECT m FROM Media m WHERE m.familyId = ?1 AND m.albumId = ?2 ORDER BY m.uploadedAt DESC")
    Page<Media> findByFamilyAndAlbumOrderByUploadedAt(UUID familyId, UUID albumId, Pageable pageable);

    Page<Media> findByUploadedByOrderByUploadedAtDesc(UUID uploadedBy, Pageable pageable);

    @Query("SELECT m FROM Media m WHERE m.familyId = ?1 AND m.type = ?2 ORDER BY m.uploadedAt DESC")
    Page<Media> findByFamilyAndType(UUID familyId, MediaType type, Pageable pageable);

    @Query("SELECT COUNT(m) FROM Media m WHERE m.familyId = ?1")
    long countByFamilyId(UUID familyId);

    @Query("SELECT COUNT(m) FROM Media m WHERE m.familyId = ?1 AND m.uploadedBy = ?2")
    long countByFamilyAndUploadedBy(UUID familyId, UUID uploadedBy);

    @Query("SELECT m FROM Media m WHERE m.familyId = ?1 AND m.uploadedAt BETWEEN ?2 AND ?3 " +
           "ORDER BY m.uploadedAt DESC")
    Page<Media> findMediaInDateRange(UUID familyId, LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);
}
