package com.familybridge.common.repository;

import com.familybridge.common.entity.FaceTag;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FaceTagRepository extends CrudRepository<FaceTag, UUID> {
    List<FaceTag> findByMediaId(UUID mediaId);

    List<FaceTag> findByMemberId(UUID memberId);

    @Query("SELECT ft FROM FaceTag ft WHERE ft.mediaId = ?1 AND ft.isConfirmed = true")
    List<FaceTag> findConfirmedFacesByMedia(UUID mediaId);

    @Query("SELECT ft FROM FaceTag ft WHERE ft.memberId = ?1 AND ft.isConfirmed = true")
    List<FaceTag> findConfirmedFacesByMember(UUID memberId);

    @Query("SELECT COUNT(ft) FROM FaceTag ft WHERE ft.mediaId = ?1 AND ft.isConfirmed = true")
    long countConfirmedFacesByMedia(UUID mediaId);
}
