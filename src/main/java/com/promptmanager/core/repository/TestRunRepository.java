package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.TestRun;
import com.promptmanager.core.domain.enums.TestRunStatus;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRunRepository extends JpaRepository<TestRun, UUID> {

    List<TestRun> findByTestSuiteId(UUID testSuiteId);

    List<TestRun> findByStatus(TestRunStatus status);
}
