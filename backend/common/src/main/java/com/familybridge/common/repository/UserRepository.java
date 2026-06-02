package com.familybridge.common.repository;

import com.familybridge.common.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends PagingAndSortingRepository<User, UUID> {
    Optional<User> findByEmail(String email);

    Optional<User> findByIdAndIsActiveTrue(UUID id);

    @Query("SELECT u FROM User u WHERE u.email = ?1 AND u.isActive = true")
    Optional<User> findActiveByEmail(String email);

    Page<User> findByIsActiveTrue(Pageable pageable);

    long countByIsActiveTrue();

    <S extends User> S save(S entity);
}
