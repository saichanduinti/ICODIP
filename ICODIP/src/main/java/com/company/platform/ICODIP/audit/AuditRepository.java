package com.company.platform.ICODIP.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditRepository
        extends JpaRepository<AuditEntity, Long> {

    List<AuditEntity> findByEntityTypeAndEntityIdOrderByCreatedAtDesc(
            String entityType,
            String entityId);
}
