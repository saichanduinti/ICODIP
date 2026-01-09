package com.company.platform.ICODIP.audit;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(
    name = "audit_log",
    indexes = {
        @Index(name = "idx_audit_entity", columnList = "entityType,entityId"),
        @Index(name = "idx_audit_action", columnList = "action"),
        @Index(name = "idx_audit_time", columnList = "createdAt")
    }
)
public class AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private String entityType;   // USER, WORKFLOW, ORDER

    @Column(nullable = false, updatable = false)
    private String entityId;

    @Column(nullable = false, updatable = false)
    private String action;       // CREATE, UPDATE, APPROVE, REJECT, LOGIN

    @Column(nullable = false, updatable = false)
    private String performedBy;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(columnDefinition = "TEXT", updatable = false)
    private String oldValue;     // JSON snapshot

    @Column(columnDefinition = "TEXT", updatable = false)
    private String newValue;     // JSON snapshot

    protected AuditEntity() {
        // JPA only
    }

    public AuditEntity(
            String entityType,
            String entityId,
            String action,
            String performedBy,
            Instant createdAt,
            String oldValue,
            String newValue) {

        this.entityType = entityType;
        this.entityId = entityId;
        this.action = action;
        this.performedBy = performedBy;
        this.createdAt = createdAt;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

	public Long getId() {
		return id;
	}

	public String getEntityType() {
		return entityType;
	}

	public String getEntityId() {
		return entityId;
	}

	public String getAction() {
		return action;
	}

	public String getPerformedBy() {
		return performedBy;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public String getOldValue() {
		return oldValue;
	}

	public String getNewValue() {
		return newValue;
	}

    // getters only (NO setters → immutable)
    
    
}
