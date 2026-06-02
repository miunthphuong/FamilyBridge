package com.familybridge.common.repository;

import com.familybridge.common.entity.FamilyMember;
import com.familybridge.common.entity.FamilyMember.MemberRole;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FamilyMemberRepository extends CrudRepository<FamilyMember, UUID> {
    Optional<FamilyMember> findByUserIdAndFamilyIdAndIsActiveTrue(UUID userId, UUID familyId);

    List<FamilyMember> findByFamilyIdAndIsActiveTrue(UUID familyId);

    List<FamilyMember> findByUserIdAndIsActiveTrue(UUID userId);

    @Query("SELECT fm FROM FamilyMember fm WHERE fm.family.id = ?1 AND fm.role = ?2 AND fm.isActive = true")
    List<FamilyMember> findByFamilyAndRoleAndActive(UUID familyId, MemberRole role);

    @Query("SELECT COUNT(fm) FROM FamilyMember fm WHERE fm.family.id = ?1 AND fm.isActive = true")
    long countActiveMembersInFamily(UUID familyId);

    @Query("SELECT CASE WHEN COUNT(fm) > 0 THEN true ELSE false END FROM FamilyMember fm " +
           "WHERE fm.user.id = ?1 AND fm.family.id = ?2 AND fm.isActive = true")
    boolean isUserMemberOfFamily(UUID userId, UUID familyId);
}
