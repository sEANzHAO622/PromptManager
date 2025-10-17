package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.AuditLog;
import com.promptmanager.core.domain.enums.AuditAction;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> {

    List<AuditLog> findByEntityId(UUID entityId);

    List<AuditLog> findByAction(AuditAction action);

    List<AuditLog> findByOccurredAtBetween(OffsetDateTime start, OffsetDateTime end);
}
