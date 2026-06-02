package com.familybridge.common.repository;

import com.familybridge.common.entity.Album;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AlbumRepository extends PagingAndSortingRepository<Album, UUID> {
    @Query("SELECT a FROM Album a WHERE a.familyId = ?1 ORDER BY a.createdAt DESC")
    Page<Album> findByFamilyIdOrderByCreatedAtDesc(UUID familyId, Pageable pageable);

    @Query("SELECT a FROM Album a WHERE a.familyId = ?1 AND a.isPublic = true ORDER BY a.createdAt DESC")
    Page<Album> findPublicAlbumsByFamily(UUID familyId, Pageable pageable);

    @Query("SELECT COUNT(a) FROM Album a WHERE a.familyId = ?1")
    long countByFamilyId(UUID familyId);
}
