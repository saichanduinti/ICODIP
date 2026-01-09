package com.company.platform.ICODIP.workflow;

import com.company.platform.ICODIP.workflow.enums.WorkflowStatus;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkflowService {

    private final WorkflowInstanceRepository instanceRepo;
    private final WorkflowHistoryRepository historyRepo;
    private final WorkflowEngine engine;

    public WorkflowService(
            WorkflowInstanceRepository instanceRepo,
            WorkflowHistoryRepository historyRepo,
            WorkflowEngine engine
    ) {
        this.instanceRepo = instanceRepo;
        this.historyRepo = historyRepo;
        this.engine = engine;
    }

    /**
     * Create new workflow instance
     */
    @Transactional
    public WorkflowInstanceEntity create(String refId, String username) {

        WorkflowInstanceEntity wf = new WorkflowInstanceEntity();
        wf.setReferenceId(refId);
        wf.setStatus(WorkflowStatus.CREATED);
        wf.setCreatedBy(username);
        wf.setCreatedAt(LocalDateTime.now());

        return instanceRepo.save(wf);
    }

    /**
     * Move workflow to next state (approve / reject / review)
     */
    @Transactional
    public WorkflowInstanceEntity move(
            Long workflowId,
            WorkflowStatus nextStatus,
            String username,
            boolean isAdmin
    ) {

        WorkflowInstanceEntity wf = instanceRepo.findById(workflowId)
                .orElseThrow(() ->
                        new WorkflowException("WORKFLOW_NOT_FOUND")
                );

        WorkflowStatus currentStatus = wf.getStatus();

        // Validate transition via engine
        if (!engine.isValidTransition(wf.getStatus(), next, isAdmin)) {
            throw new WorkflowException("INVALID_WORKFLOW_TRANSITION");
        }


        // Update workflow state
        wf.setStatus(nextStatus);
        instanceRepo.save(wf);

        // Save history
        WorkflowHistoryEntity history = new WorkflowHistoryEntity(
                wf.getId(),
                currentStatus,
                nextStatus,
                username,
                LocalDateTime.now()
        );

        historyRepo.save(history);

        return wf;
    }
}
