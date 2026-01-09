package com.company.platform.ICODIP.workflow;

import com.company.platform.ICODIP.workflow.enums.WorkflowStatus;
import org.springframework.stereotype.Component;

@Component
public class WorkflowEngine {

    public boolean isValidTransition(
            WorkflowStatus current,
            WorkflowStatus next,
            boolean isAdmin
    ) {

        return switch (current) {
            case CREATED -> next == WorkflowStatus.SUBMITTED;
            case SUBMITTED -> isAdmin && next == WorkflowStatus.APPROVED;
            default -> false;
        };
    }
}
