package com.familybridge.common.repository;

import com.familybridge.common.entity.Event;
import com.familybridge.common.entity.Event.EventType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface EventRepository extends PagingAndSortingRepository<Event, UUID> {
    @Query("SELECT e FROM Event e WHERE e.familyId = ?1 ORDER BY e.eventDate ASC")
    Page<Event> findByFamilyIdOrderByEventDate(UUID familyId, Pageable pageable);

    @Query("SELECT e FROM Event e WHERE e.familyId = ?1 AND e.type = ?2 ORDER BY e.eventDate ASC")
    Page<Event> findByFamilyAndType(UUID familyId, EventType type, Pageable pageable);

    @Query("SELECT e FROM Event e WHERE e.familyId = ?1 AND e.eventDate BETWEEN ?2 AND ?3 " +
           "ORDER BY e.eventDate ASC")
    List<Event> findUpcomingEvents(UUID familyId, LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT e FROM Event e WHERE e.relatedMemberId = ?1 ORDER BY e.eventDate ASC")
    List<Event> findByRelatedMemberId(UUID memberId);

    @Query("SELECT COUNT(e) FROM Event e WHERE e.familyId = ?1 AND e.eventDate > CURRENT_TIMESTAMP")
    long countUpcomingEvents(UUID familyId);
}
