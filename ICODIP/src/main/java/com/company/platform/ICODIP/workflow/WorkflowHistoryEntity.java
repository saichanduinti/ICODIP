package com.company.platform.ICODIP.workflow;

import com.company.platform.ICODIP.workflow.enums.WorkflowStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_history")
public class WorkflowHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long workflowId;

    @Enumerated(EnumType.STRING)
    private WorkflowStatus fromStatus;

    @Enumerated(EnumType.STRING)
    private WorkflowStatus toStatus;

    private String actionBy;

    private LocalDateTime actionAt;

    // ✅ REQUIRED by Hibernate
    public WorkflowHistoryEntity() {}

    // ✅ REQUIRED by your service
    public WorkflowHistoryEntity(
            Long workflowId,
            WorkflowStatus fromStatus,
            WorkflowStatus toStatus,
            String actionBy,
            LocalDateTime actionAt
    ) {
        this.workflowId = workflowId;
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.actionBy = actionBy;
        this.actionAt = actionAt;
    }
}
