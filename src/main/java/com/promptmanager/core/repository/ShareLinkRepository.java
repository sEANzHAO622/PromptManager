package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.ShareLink;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShareLinkRepository extends JpaRepository<ShareLink, UUID> {

    Optional<ShareLink> findByToken(String token);

    List<ShareLink> findByPromptId(UUID promptId);

    List<ShareLink> findByPromptIdAndIsActiveTrue(UUID promptId);
}
