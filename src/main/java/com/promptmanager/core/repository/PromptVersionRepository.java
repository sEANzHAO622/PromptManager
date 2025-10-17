package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.PromptVersion;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromptVersionRepository extends JpaRepository<PromptVersion, UUID> {

    List<PromptVersion> findByPromptId(UUID promptId);

    Optional<PromptVersion> findByPromptIdAndVersionNumber(UUID promptId, Integer versionNumber);

    List<PromptVersion> findByPromptIdAndIsActiveTrue(UUID promptId);
}
