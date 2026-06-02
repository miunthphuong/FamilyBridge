package com.familybridge.common.repository;

import com.familybridge.common.entity.Invitation;
import com.familybridge.common.entity.Invitation.InviteStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InvitationRepository extends PagingAndSortingRepository<Invitation, UUID> {
    @Query("SELECT i FROM Invitation i WHERE i.token = ?1")
    Optional<Invitation> findByToken(String token);

    @Query("SELECT i FROM Invitation i WHERE i.familyId = ?1 AND i.status = ?2 ORDER BY i.createdAt DESC")
    Page<Invitation> findByFamilyAndStatus(UUID familyId, InviteStatus status, Pageable pageable);

    @Query("SELECT i FROM Invitation i WHERE i.email = ?1 AND i.status = ?2 ORDER BY i.createdAt DESC")
    List<Invitation> findByEmailAndStatus(String email, InviteStatus status);

    @Query("SELECT i FROM Invitation i WHERE i.familyId = ?1 ORDER BY i.createdAt DESC")
    Page<Invitation> findByFamilyIdOrderByCreatedAtDesc(UUID familyId, Pageable pageable);

    @Query("SELECT COUNT(i) FROM Invitation i WHERE i.familyId = ?1 AND i.status = 'PENDING' AND i.expiresAt > CURRENT_TIMESTAMP")
    long countPendingValidInvitations(UUID familyId);

    @Query("SELECT i FROM Invitation i WHERE i.status = 'PENDING' AND i.expiresAt <= CURRENT_TIMESTAMP")
    List<Invitation> findExpiredPendingInvitations();
}
