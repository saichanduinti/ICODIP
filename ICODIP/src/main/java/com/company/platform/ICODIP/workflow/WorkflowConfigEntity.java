package com.company.platform.ICODIP.workflow;

import jakarta.persistence.*;

@Entity
@Table(
    name = "workflow_config",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"workflow_type", "from_state", "to_state"}
    )
)
public class WorkflowConfigEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String workflowType;   // USER_ONBOARDING, ORDER_APPROVAL

    @Column(nullable = false)
    private String fromState;

    @Column(nullable = false)
    private String toState;

    @Column(nullable = false)
    private String allowedRole;    // ADMIN, MANAGER, REVIEWER

    @Column(nullable = false)
    private boolean active = true;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getWorkflowType() {
		return workflowType;
	}

	public void setWorkflowType(String workflowType) {
		this.workflowType = workflowType;
	}

	public String getFromState() {
		return fromState;
	}

	public void setFromState(String fromState) {
		this.fromState = fromState;
	}

	public String getToState() {
		return toState;
	}

	public void setToState(String toState) {
		this.toState = toState;
	}

	public String getAllowedRole() {
		return allowedRole;
	}

	public void setAllowedRole(String allowedRole) {
		this.allowedRole = allowedRole;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

    // getters & setters
    
}
