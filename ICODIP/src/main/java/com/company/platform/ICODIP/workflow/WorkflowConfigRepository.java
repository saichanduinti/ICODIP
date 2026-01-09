package com.company.platform.ICODIP.workflow;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkflowConfigRepository
        extends JpaRepository<WorkflowConfigEntity, Long> {

    Optional<WorkflowConfigEntity>
    findByWorkflowTypeAndFromStateAndToStateAndActiveTrue(
            String workflowType,
            String fromState,
            String toState);
}
