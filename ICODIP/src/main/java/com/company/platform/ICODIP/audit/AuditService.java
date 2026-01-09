package com.company.platform.ICODIP.audit;

import com.company.platform.security.SecurityUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class AuditService {

    private final AuditRepository auditRepository;
    private final ObjectMapper objectMapper;

    public AuditService(
            AuditRepository auditRepository,
            ObjectMapper objectMapper) {

        this.auditRepository = auditRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void log(
            String entityType,
            Object entityId,
            String action,
            Object oldValue,
            Object newValue) {

        auditRepository.save(
                new AuditEntity(
                        entityType,
                        String.valueOf(entityId),
                        action,
                        currentUser(),
                        Instant.now(),
                        toJson(oldValue),
                        toJson(newValue)
                )
        );
    }

    private String currentUser() {
        return SecurityUtil.getCurrentUsername() != null
                ? SecurityUtil.getCurrentUsername()
                : "SYSTEM";
    }

    private String toJson(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(value);
        } catch (Exception e) {
            return "{\"error\":\"serialization_failed\"}";
        }
    }
}
