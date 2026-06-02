package com.familybridge.common.repository;

import com.familybridge.common.entity.Family;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FamilyRepository extends PagingAndSortingRepository<Family, UUID> {
    @Query("SELECT f FROM Family f WHERE f.createdBy = ?1")
    Page<Family> findByCreatedBy(UUID createdBy, Pageable pageable);

    @Query("SELECT f FROM Family f JOIN FamilyMember fm ON f.id = fm.family.id " +
           "WHERE fm.user.id = ?1 AND fm.isActive = true")
    Page<Family> findActiveFamiliesForUser(UUID userId, Pageable pageable);

    @Query("SELECT COUNT(fm) FROM FamilyMember fm WHERE fm.family.id = ?1 AND fm.isActive = true")
    long countActiveMembersInFamily(UUID familyId);
}
