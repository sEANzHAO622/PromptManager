package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.Prompt;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromptRepository extends JpaRepository<Prompt, UUID> {

    List<Prompt> findByOwnerId(UUID ownerId);
}
