package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.TestCase;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, UUID> {

    List<TestCase> findByTestSuiteId(UUID testSuiteId);
}
