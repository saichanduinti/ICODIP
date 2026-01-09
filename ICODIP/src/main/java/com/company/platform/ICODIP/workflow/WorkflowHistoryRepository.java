package com.company.platform.ICODIP.workflow;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowHistoryRepository
        extends JpaRepository<WorkflowHistoryEntity, Long> {
}
