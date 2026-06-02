package com.familybridge.common.repository;

import com.familybridge.common.entity.CallTranscript;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CallTranscriptRepository extends CrudRepository<CallTranscript, UUID> {
    @Query("SELECT ct FROM CallTranscript ct WHERE ct.callId = ?1")
    Optional<CallTranscript> findByCallId(UUID callId);

    @Query("SELECT COUNT(ct) FROM CallTranscript ct WHERE ct.callId IN " +
           "(SELECT c.id FROM Call c WHERE c.familyId = ?1)")
    long countTranscriptsInFamily(UUID familyId);
}
