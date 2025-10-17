package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.PlazaItem;
import com.promptmanager.core.domain.enums.PlazaItemStatus;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlazaItemRepository extends JpaRepository<PlazaItem, UUID> {

    List<PlazaItem> findByStatus(PlazaItemStatus status);

    List<PlazaItem> findByAuthorId(UUID authorId);
}
