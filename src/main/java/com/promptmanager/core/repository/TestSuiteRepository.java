package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.TestSuite;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestSuiteRepository extends JpaRepository<TestSuite, UUID> {

    List<TestSuite> findByPromptVersionId(UUID promptVersionId);
}
