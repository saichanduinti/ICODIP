package com.company.platform.ICODIP.workflow;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowInstanceRepository
        extends JpaRepository<WorkflowInstanceEntity, Long> {
}
