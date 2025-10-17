package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.AccessGrant;
import com.promptmanager.core.domain.enums.AccessLevel;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessGrantRepository extends JpaRepository<AccessGrant, UUID> {

    List<AccessGrant> findByPromptId(UUID promptId);

    List<AccessGrant> findByUserId(UUID userId);

    Optional<AccessGrant> findByPromptIdAndUserId(UUID promptId, UUID userId);

    List<AccessGrant> findByPromptIdAndAccessLevel(UUID promptId, AccessLevel accessLevel);
}
